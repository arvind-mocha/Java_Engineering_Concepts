import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.Properties;

public class JdbcExcercises {
    // Learning order: tables and constraints, JDBC connections, table creation,
    // inserts, SELECT and ResultSet, parameterized queries, updates and deletes,
    // relationships and joins, transactions, and DAO organization.

    public static void invokeProblems() {
        // createSocialMediaTablesSqlExample();
        try {
            // connectToDatabaseExample();
            // callLikePostProcedureExample();
            userPostCountsFunctionExample();
        } catch (SQLException e) {
            // Preserve the original cause and fail visibly if the exercise fails.
            throw new IllegalStateException(
                    "JDBC exercise failed (SQLState: " + e.getSQLState() + "). "
                            + "Check the database settings and the original SQLException below.", e);
        }
    }

    public static void main(String[] args) {
        invokeProblems();
    }

    public static void userPostCountsFunctionExample() throws SQLException {
        long minimumPosts = 5L;
        try (Connection connection = openConnection()) {
            createUserPostCountsFunction(connection);
            System.out.println("Function created or replaced: public.get_user_post_counts");
            printUserPostCounts(connection, minimumPosts);
        }
        System.out.println("Connection closed.");
        // With the original seed data and minimumPosts = 5:
        // User ID | Username | Post count
        // 1 | arvind | 5
        // 2 | maya | 5
        // ...
        // Rows returned: 20
        // Try minimumPosts = 0 to include users who have never posted,
        // or 1000 to exercise the empty-result path with the original seed data.
    }

    /**
     * Create a table-returning function in PostgreSQL. RETURNS TABLE defines
     * the result columns; RETURN QUERY adds every row of the SELECT to the result.
     * LEFT JOIN retains users without posts. COUNT(p.id), unlike COUNT(*),
     * returns zero for those users. HAVING filters the aggregated groups.
     * Qualified names avoid ambiguity with the function's output column names.
     * STABLE declares that the function reads data without modifying it.
     */
    public static void createUserPostCountsFunction(Connection connection) throws SQLException {
        String sql = """
                CREATE OR REPLACE FUNCTION public.get_user_post_counts(p_min_posts BIGINT)
                RETURNS TABLE (
                    user_id BIGINT,
                    username VARCHAR,
                    post_count BIGINT
                )
                LANGUAGE plpgsql
                STABLE
                AS $$
                BEGIN
                    IF p_min_posts IS NULL OR p_min_posts < 0 THEN
                        RAISE EXCEPTION 'Minimum post count must be nonnegative'
                            USING ERRCODE = '22023';
                    END IF;

                    RETURN QUERY
                    SELECT u.id, u.username, COUNT(p.id)
                    FROM public.users u
                    LEFT JOIN public.posts p ON p.user_id = u.id
                    GROUP BY u.id, u.username
                    HAVING COUNT(p.id) >= p_min_posts;
                END;
                $$;
                """;
        try (Statement statement = connection.createStatement()) {
            statement.execute(sql);
        }
    }

    /**
     * Problem 4 (JDBC / multiple rows): Read a table-returning function's results.
     * Use SELECT FROM the function with PreparedStatement, not CALL.
     * setLong binds the minimum count as a BIGINT input parameter.
     * executeQuery returns a ResultSet positioned BEFORE its first row.
     * Each next() advances to another row; false means there are no more rows.
     * Use while, rather than if, to process every row, including an empty result.
     * Named getters read the current row's columns: BIGINT -> long, VARCHAR -> String.
     * The outer ORDER BY guarantees the displayed order of the returned rows.
     * Resources stay open during iteration and close in reverse declaration order.
     * The caller owns the connection; this method closes its statement and result.
     * Returns the number of rows printed. No application-side list is needed.
     * This small example uses the driver's default fetching behavior; iterating
     * with next() does not by itself enable server-side streaming for large results.
     */
    public static int printUserPostCounts(Connection connection, long minimumPosts) throws SQLException {
        String sql = """
                SELECT user_id, username, post_count
                FROM public.get_user_post_counts(?)
                ORDER BY post_count DESC, user_id
                """;
        int rowCount = 0;
        try (PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setLong(1, minimumPosts);
            try (ResultSet result = statement.executeQuery()) {
                System.out.println("Users with at least " + minimumPosts + " posts:");
                System.out.println("User ID | Username | Post count");
                while (result.next()) {
                    long userId = result.getLong("user_id");
                    String username = result.getString("username");
                    long postCount = result.getLong("post_count");
                    System.out.println(userId + " | " + username + " | " + postCount);
                    rowCount++;
                }
            }
        }
        if (rowCount == 0) {
            System.out.println("No users match the minimum post count.");
        }
        System.out.println("Rows returned: " + rowCount);
        return rowCount;
    }

    public static void callLikePostProcedureExample() throws SQLException {
        long userId = 2L;
        long postId = 10L;

        try (Connection connection = openConnection()) {
            createLikePostProcedure(connection);
            System.out.println("Procedure created or replaced: public.like_post");
            likePost(connection, userId, postId);
            System.out.println("Procedure executed: public.like_post(" + userId + ", " + postId + ")");

            // like_post has no return value. Query the table to verify its effect.
            String sql = "SELECT EXISTS (SELECT 1 FROM public.likes WHERE user_id = ? AND post_id = ?)";
            try (PreparedStatement statement = connection.prepareStatement(sql)) {
                statement.setLong(1, userId);
                statement.setLong(2, postId);
                try (ResultSet result = statement.executeQuery()) {
                    if (!result.next()) {
                        throw new SQLException("Like verification returned no result row.");
                    }
                    System.out.println("Like exists: " + result.getBoolean(1));
                }
            }
        }
        System.out.println("Connection closed.");
        // Expected output:
        // Procedure created or replaced: public.like_post
        // Procedure executed: public.like_post(2, 10)
        // Like exists: true
        // Connection closed.
        // Auto-commit persists the like. Running again keeps the existing like.
    }

    /**
     * Create the stored procedure in the connected database before calling it.
     * CREATE OR REPLACE installs this definition on every invocation, including
     * when the procedure already exists. Existing likes are not removed.
     * The connection user needs CREATE on the public schema for a new procedure
     * and ownership privileges to replace an existing one.
     * A Statement is appropriate for this fixed DDL, which has no input values.
     * The caller owns the connection; this method closes only its Statement.
     */
    public static void createLikePostProcedure(Connection connection) throws SQLException {
        String sql = """
                CREATE OR REPLACE PROCEDURE public.like_post(
                    IN p_user_id BIGINT,
                    IN p_post_id BIGINT
                )
                LANGUAGE plpgsql
                AS $$
                BEGIN
                    INSERT INTO public.likes (user_id, post_id)
                    VALUES (p_user_id, p_post_id)
                    ON CONFLICT (user_id, post_id) DO NOTHING;
                END;
                $$;
                """;

        try (Statement statement = connection.createStatement()) {
            statement.execute(sql);
        }
    }

    /**
     * Problem 3 (JDBC / stored procedures): Create and call like_post in the example.
     * Requirements: userId and postId must identify existing users/posts.
     * Before calling this helper, the example runs createLikePostProcedure.
     * The caller supplies and owns the open connection; this method closes only
     * its CallableStatement and does not commit or close the supplied connection.
     *
     * prepareCall creates a CallableStatement for a stored routine.
     * {call ...} is JDBC escape syntax; the driver translates it to PostgreSQL CALL.
     * openConnection configures escapeSyntaxCallMode=callIfNoReturn for procedures.
     * The two ? placeholders are input parameters, numbered from 1.
     * setLong matches PostgreSQL BIGINT and avoids building SQL from user input.
     * execute runs the procedure. Its boolean result describes whether the first
     * result is a ResultSet; it does NOT indicate whether a like was inserted.
     * This procedure has no OUT parameters and no Boolean return value.
     * The example uses a separate SELECT EXISTS to print the resulting state;
     * true means the like exists, including when it was already present.
     * follow_user is a FUNCTION returning BOOLEAN, invoked differently from this
     * procedure (for example SELECT public.follow_user(?, ?)).
     *
     * Practice: run twice, change the IDs, then try a nonexistent ID and inspect
     * the foreign-key SQLException. ON CONFLICT handles duplicate likes only.
     */
    public static void likePost(Connection connection, long userId, long postId) throws SQLException {
        try (CallableStatement statement = connection.prepareCall("{call public.like_post(?, ?)}")) {
            statement.setLong(1, userId);
            statement.setLong(2, postId);
            statement.execute();
        }
    }

    public static void connectToDatabaseExample() throws SQLException {
        // The caller owns the returned connection. Try-with-resources closes it
        // automatically, including when validation or printing throws an exception.
        try (Connection connection = openConnection()) {
            if (!connection.isValid(2)) {
                throw new SQLException("PostgreSQL connection failed validation.");
            }

            System.out.println("Connected to PostgreSQL!");
            System.out.println("Database: " + connection.getCatalog());
            System.out.println("User: " + connection.getMetaData().getUserName());
            System.out.println("Connection valid: true");
            System.out.println("Auto-commit: " + connection.getAutoCommit());
        }
        System.out.println("Connection closed.");
        // Expected output with the default local settings:
        // Connected to PostgreSQL!
        // Database: instagram_practice
        // User: arvindl
        // Connection valid: true
        // Auto-commit: true
        // Connection closed.
        // This exercise does not create tables or modify records.
    }

    /**
     * Problem 2 (JDBC / connections): Open a connection to instagram_practice.
     * Return an OPEN Connection; the caller must close it after use.
     *
     * JDBC is Java's standard database API. java.sql comes with the JDK.
     * The PostgreSQL JDBC driver (configured in build.gradle) implements that
     * API and communicates with PostgreSQL. Its JAR must be on the runtime
     * classpath. Modern drivers register automatically; Class.forName is not needed.
     *
     * URL: jdbc:postgresql://localhost:5432/instagram_practice
     * - jdbc: identifies a JDBC URL.
     * - postgresql: selects the PostgreSQL driver.
     * - localhost: the server is running on this computer.
     * - 5432: the server's TCP port.
     * - instagram_practice: an existing database, not a table or schema.
     *
     * DriverManager selects a driver that understands the URL and asks it to
     * establish a session using the supplied database username and password.
     * Connection represents that session; it is not the database itself.
     * Closing the connection releases resources; the server and stored data remain.
     *
     * The local Postgres.app server currently accepts this user without a
     * password. An empty password here does not bypass server authentication.
     * Optional DB_URL, DB_USER, and DB_PASSWORD environment variables override
     * the defaults. Do not put real passwords in source code.
     *
     * SQLException reports database/connection errors and provides a SQLState.
     * A missing driver commonly causes "No suitable driver"; an unavailable
     * server commonly causes "Connection refused". isValid(2) checks the live
     * connection with a two-second validation timeout, not a connection timeout.
     * New JDBC connections default to auto-commit: statements commit individually.
     * We will disable it explicitly when learning multi-statement transactions.
     *
     * Run: ./gradlew runJdbc (or run Main from IntelliJ after reloading Gradle).
     * Practice:
     * 1. Explain why java.sql imports alone do not install a PostgreSQL driver.
     * 2. Set DB_URL to a nonexistent database and inspect the SQLException cause.
     * 3. Explain why the try-with-resources belongs in the example, not here:
     *    closing here would return a connection that the caller cannot use.
     */
    public static Connection openConnection() throws SQLException {
        String url = System.getenv().getOrDefault(
                "DB_URL", "jdbc:postgresql://localhost:5432/instagram_practice");
        String username = System.getenv().getOrDefault("DB_USER", "arvindl");
        String password = System.getenv().getOrDefault("DB_PASSWORD", "");

        Properties properties = new Properties();
        properties.setProperty("user", username);
        properties.setProperty("password", password);
        // Translate {call procedure(...)} into CALL rather than SELECT.
        properties.setProperty("escapeSyntaxCallMode", "callIfNoReturn");
        return DriverManager.getConnection(url, properties);
    }

    public static void createSocialMediaTablesSqlExample() {
        System.out.println("Create Instagram practice tables SQL:");
        System.out.println(createSocialMediaTablesSql());
        // Expected output: CREATE TABLE statements for all nine tables,
        // followed by CREATE INDEX statements for common lookup columns.
        // This example prints SQL only; it does not execute it.
        // The tables already exist in instagram_practice.
    }

    /**
     * Problem 1 (Database basics / DDL): Understand the social-media schema.
     * DDL (Data Definition Language) defines tables, constraints, and indexes.
     * The SQL below matches database/instagram/schema.sql.
     *
     * Tables: users, posts, post_media, comments, likes, follows, hashtags,
     * post_hashtags, and saved_posts.
     *
     * Concepts to identify:
     * - PRIMARY KEY: uniquely identifies a row; can contain multiple columns.
     * - IDENTITY: generates an ID when an INSERT does not supply one.
     * - FOREIGN KEY / REFERENCES: requires a related record to exist.
     * - ON DELETE CASCADE: removes dependent records when a parent is deleted.
     * - UNIQUE: prevents duplicate usernames, emails, or relationships.
     * - NOT NULL: requires a value; DEFAULT supplies an omitted value.
     * - CHECK: enforces a rule, such as preventing self-follows.
     * - TIMESTAMPTZ: stores an instant displayed in the session's time zone.
     * - INDEX: supports lookups; primary/unique keys already have indexes.
     *
     * Practice:
     * 1. Explain why users must be created before posts.
     * 2. Identify the one-to-many and many-to-many relationships.
     * 3. Explain how the likes primary key prevents liking the same post twice.
     * 4. Predict what happens to a user's posts when that user is deleted.
     * 5. Identify which columns allow NULL and why that might be useful.
     *
     * This method only returns SQL. Execute it only in a new, empty database;
     * our instagram_practice database has already been created and populated.
     */
    public static String createSocialMediaTablesSql() {
        return """
                -- Run in a NEW, empty instagram_practice database before seed.sql.
                -- Both files can be applied in one transaction with psql --single-transaction.
                -- Intentionally fails if tables already exist; never drops existing data.
                
                CREATE TABLE users (
                    id BIGINT GENERATED BY DEFAULT AS IDENTITY PRIMARY KEY,
                    username VARCHAR(30) NOT NULL UNIQUE,
                    email VARCHAR(254) NOT NULL UNIQUE,
                    display_name VARCHAR(100) NOT NULL,
                    bio VARCHAR(300),
                    is_private BOOLEAN NOT NULL DEFAULT FALSE,
                    created_at TIMESTAMPTZ NOT NULL DEFAULT CURRENT_TIMESTAMP,
                    CHECK (char_length(username) >= 3)
                );
                
                CREATE TABLE posts (
                    id BIGINT GENERATED BY DEFAULT AS IDENTITY PRIMARY KEY,
                    user_id BIGINT NOT NULL REFERENCES users(id) ON DELETE CASCADE,
                    caption TEXT,
                    location VARCHAR(120),
                    created_at TIMESTAMPTZ NOT NULL DEFAULT CURRENT_TIMESTAMP
                );
                
                CREATE TABLE post_media (
                    id BIGINT GENERATED BY DEFAULT AS IDENTITY PRIMARY KEY,
                    post_id BIGINT NOT NULL REFERENCES posts(id) ON DELETE CASCADE,
                    media_url TEXT NOT NULL,
                    media_type VARCHAR(10) NOT NULL CHECK (media_type IN ('image', 'video')),
                    position INTEGER NOT NULL CHECK (position > 0),
                    UNIQUE (post_id, position)
                );
                
                CREATE TABLE comments (
                    id BIGINT GENERATED BY DEFAULT AS IDENTITY PRIMARY KEY,
                    post_id BIGINT NOT NULL REFERENCES posts(id) ON DELETE CASCADE,
                    user_id BIGINT NOT NULL REFERENCES users(id) ON DELETE CASCADE,
                    body TEXT NOT NULL CHECK (char_length(trim(body)) > 0),
                    created_at TIMESTAMPTZ NOT NULL DEFAULT CURRENT_TIMESTAMP
                );
                
                CREATE TABLE likes (
                    user_id BIGINT NOT NULL REFERENCES users(id) ON DELETE CASCADE,
                    post_id BIGINT NOT NULL REFERENCES posts(id) ON DELETE CASCADE,
                    created_at TIMESTAMPTZ NOT NULL DEFAULT CURRENT_TIMESTAMP,
                    PRIMARY KEY (user_id, post_id)
                );
                
                CREATE TABLE follows (
                    follower_id BIGINT NOT NULL REFERENCES users(id) ON DELETE CASCADE,
                    following_id BIGINT NOT NULL REFERENCES users(id) ON DELETE CASCADE,
                    created_at TIMESTAMPTZ NOT NULL DEFAULT CURRENT_TIMESTAMP,
                    PRIMARY KEY (follower_id, following_id),
                    CHECK (follower_id <> following_id)
                );
                
                CREATE TABLE hashtags (
                    id BIGINT GENERATED BY DEFAULT AS IDENTITY PRIMARY KEY,
                    name VARCHAR(50) NOT NULL UNIQUE,
                    CHECK (name ~ '^[a-z0-9_]+$')
                );
                
                CREATE TABLE post_hashtags (
                    post_id BIGINT NOT NULL REFERENCES posts(id) ON DELETE CASCADE,
                    hashtag_id BIGINT NOT NULL REFERENCES hashtags(id) ON DELETE CASCADE,
                    PRIMARY KEY (post_id, hashtag_id)
                );
                
                CREATE TABLE saved_posts (
                    user_id BIGINT NOT NULL REFERENCES users(id) ON DELETE CASCADE,
                    post_id BIGINT NOT NULL REFERENCES posts(id) ON DELETE CASCADE,
                    created_at TIMESTAMPTZ NOT NULL DEFAULT CURRENT_TIMESTAMP,
                    PRIMARY KEY (user_id, post_id)
                );
                
                -- PostgreSQL indexes primary/unique keys automatically. These indexes support
                -- queries through foreign keys not already leading a composite primary key.
                CREATE INDEX idx_posts_user_id ON posts(user_id);
                CREATE INDEX idx_posts_created_at ON posts(created_at);
                CREATE INDEX idx_comments_post_id ON comments(post_id);
                CREATE INDEX idx_comments_user_id ON comments(user_id);
                CREATE INDEX idx_likes_post_id ON likes(post_id);
                CREATE INDEX idx_follows_following_id ON follows(following_id);
                CREATE INDEX idx_post_hashtags_hashtag_id ON post_hashtags(hashtag_id);
                CREATE INDEX idx_saved_posts_post_id ON saved_posts(post_id);
                """;
    }
}
