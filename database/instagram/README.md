# Instagram-style PostgreSQL practice database

Created on the locally installed Postgres.app PostgreSQL 18.6 server.
All records are synthetic. Media URLs are placeholders.

## Connect from Postico

Create a new PostgreSQL connection using these settings:

| Setting | Value |
| --- | --- |
| Connection name | Instagram Practice |
| Host | localhost |
| Port | 5432 |
| User | arvindl |
| Password | Leave blank; the local connection was verified without a password |
| Database | instagram_practice |

No SSH tunnel is required. Keep Postgres.app running. Open the connection and
browse the `public` schema. Use Postico's SQL Query view to run queries.
These settings were verified over TCP using `psql -h localhost`, not just a socket.

JDBC URL for the later Java exercises:

```text
jdbc:postgresql://localhost:5432/instagram_practice
```

The Java project includes the PostgreSQL JDBC driver as a Gradle runtime
dependency. This setup did not change PostgreSQL authentication or existing databases.

## Run the JDBC exercises

From the project root, with Postgres.app running:

```sh
./gradlew runJdbc
```

Alternatively, reload the Gradle project in IntelliJ and run `Main` or
`JdbcExcercises.main`. The Gradle task includes the driver on the runtime
classpath; running with only `build/classes/java/main` will omit the driver.

`JdbcExcercises.invokeProblems()` selects the active example. It currently runs
`userPostCountsFunctionExample()`, which creates or replaces the PostgreSQL
function `public.get_user_post_counts(BIGINT)` from its embedded SQL definition.
It returns a table with `user_id`, `username`, and `post_count` for users meeting
the minimum count. A `PreparedStatement` executes `SELECT ... FROM` the function;
a `while (result.next())` loop reads and prints every returned row.

The default minimum is 5, returning 20 users in the original seed data. Set
`minimumPosts` to 0 to include all 50 users (including five with zero posts), or
1000 to print the empty-result message. The query counts posts with a LEFT JOIN,
GROUP BY, and HAVING. COUNT(p.id) gives zero for users with no posts. The calling
SELECT orders results by post count descending, then user ID. Negative or NULL
minimum counts raise a database error. The function reads data without changing
records; its definition is saved in the database.

You can also call it in Postico:

```sql
SELECT * FROM public.get_user_post_counts(5)
ORDER BY post_count DESC, user_id;
```

The earlier `callLikePostProcedureExample()` remains available. It creates or
replaces `public.like_post`, calls it with `(2, 10)` using `CallableStatement`,
and verifies the like exists. Auto-commit persists that like; repeated calls
do not duplicate it. The connection-only example is `connectToDatabaseExample()`.
All examples close their JDBC resources automatically, and the base tables must
already exist. The routine definitions are embedded in Java rather than in
schema.sql or seed.sql.

`openConnection()` sets `escapeSyntaxCallMode=callIfNoReturn` so PostgreSQL JDBC
translates procedure calls into `CALL`. Database errors propagate with the
original `SQLException` as the cause. The Boolean from `CallableStatement.execute()`
describes the result type, not whether a like was added; the example verifies
the resulting table state with a separate `SELECT EXISTS` query.

Optional environment variables `DB_URL`, `DB_USER`, and `DB_PASSWORD` override
the local defaults. Set these in your shell or IntelliJ run configuration when
using another database or credentials. The defaults match the Postico settings above.

## Tables and starting row counts

| Table | Rows | Meaning |
| --- | ---: | --- |
| users | 50 | Accounts, profiles, and privacy flags |
| posts | 200 | Captions, authors, locations, and timestamps |
| post_media | 250 | Images/videos; some posts contain multiple media items |
| comments | 600 | User comments on posts |
| likes | 1,699 | One like per user/post pair |
| follows | 276 | Directed follower/following relationships |
| hashtags | 12 | Unique tag names without the # prefix |
| post_hashtags | 380 | Links between posts and tags |
| saved_posts | 260 | User bookmarks |

## Relationships

```mermaid
erDiagram
    users ||--o{ posts : authors
    posts ||--o{ post_media : contains
    users ||--o{ comments : writes
    posts ||--o{ comments : receives
    users ||--o{ likes : gives
    posts ||--o{ likes : receives
    users ||--o{ follows : follower
    users ||--o{ follows : following
    posts ||--o{ post_hashtags : tagged
    hashtags ||--o{ post_hashtags : labels
    users ||--o{ saved_posts : saves
    posts ||--o{ saved_posts : bookmarked
```

`follows.follower_id` is the person doing the following; `following_id` is the
account they follow. Self-follows and duplicate relationships are rejected.
Likes, follows, post tags, and saved posts use composite primary keys.
Foreign keys enforce relationships, with cascading deletion of dependent rows.
Deleting a user therefore also deletes their posts and dependent interactions.
The privacy flag is sample profile data; access rules and follow approvals
are not implemented in this learning schema.

## Learn with the data

Start here in Postico:

```sql
SELECT id, username, display_name
FROM users
ORDER BY id
LIMIT 10;
```

Then run queries individually from `queries.sql`: joins, counts including zero,
most-liked posts, following lists, a feed, and hashtag searches. The file also
contains exercises to solve yourself.

Useful cases in the initial dataset:

- Users 46–50 have no posts.
- Users 49–50 neither follow anyone nor have followers.
- Posts 181–200 have no likes or comments.
- Posts 191–200 have no hashtags.
- Every fourth post has two media items.
- Some bios, captions, and locations are NULL.
- Dates are fixed in 2026, so use explicit ranges when practicing date filters.

When counting likes and comments together, aggregate each table separately
before joining, or understand how joining both can multiply rows.

## SQL files and reproduction

- `schema.sql`: table definitions, constraints, and indexes.
- `seed.sql`: deterministic bulk inserts and identity sequence updates.
- `queries.sql`: verified example queries and practice prompts.

The database is already created and populated. Do not rerun the schema/seed
against it. The scripts intentionally fail on existing objects/data rather
than deleting or silently replacing your work.

To reproduce into a separate NEW database, create it first and apply both files
in a single transaction. For example, from the project root:

```sh
/Applications/Postgres.app/Contents/Versions/latest/bin/createdb -h localhost -p 5432 -U arvindl instagram_practice_copy
/Applications/Postgres.app/Contents/Versions/latest/bin/psql -X -w -h localhost -p 5432 -U arvindl -d instagram_practice_copy -v ON_ERROR_STOP=1 --single-transaction -f database/instagram/schema.sql -f database/instagram/seed.sql
```

Validation completed: all nine row counts, 12 foreign keys, the zero-activity
cases above, and all six example queries.
