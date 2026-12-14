-- Synthetic learning data only. URLs are placeholders, not real hosted media.
-- Fixed timestamps and formulas make the dataset reproducible.
SET TIME ZONE 'UTC';

INSERT INTO users (id, username, email, display_name, bio, is_private, created_at)
SELECT n,
       CASE WHEN n <= 10 THEN
           (ARRAY['arvind', 'maya', 'ravi', 'sarah', 'alex', 'priya',
                  'daniel', 'nina', 'omar', 'zoe'])[n]
           ELSE 'creator_' || n END,
       'student' || n || '@example.com',
       CASE WHEN n <= 10 THEN
           (ARRAY['Arvind', 'Maya', 'Ravi', 'Sarah', 'Alex', 'Priya',
                  'Daniel', 'Nina', 'Omar', 'Zoe'])[n]
           ELSE 'Creator ' || n END,
       CASE WHEN n % 7 = 0 THEN NULL ELSE
           (ARRAY['Travel and photography', 'Food explorer', 'Learning Java',
                  'Fitness journey', 'Art and everyday life'])[1 + (n % 5)] END,
       n % 6 = 0,
       TIMESTAMPTZ '2026-01-01 09:00:00+00' + n * INTERVAL '1 day'
FROM generate_series(1, 50) AS s(n);

-- Users 46-50 have no posts. Some posts have no caption or location.
INSERT INTO posts (id, user_id, caption, location, created_at)
SELECT n, 1 + ((n - 1) % 45),
       CASE WHEN n % 11 = 0 THEN NULL ELSE
           (ARRAY['Morning coffee and Java practice', 'A walk through the city',
                  'Weekend hiking adventure', 'Homemade dinner tonight',
                  'Small progress every day', 'Sunset worth sharing',
                  'New personal best', 'A little creative inspiration'])
                  [1 + ((n - 1) % 8)] || ' | post ' || n END,
       CASE WHEN n % 4 = 0 THEN NULL ELSE
           (ARRAY['Toronto', 'Vancouver', 'Montreal', 'Calgary', 'Ottawa'])
           [1 + ((n - 1) % 5)] END,
       TIMESTAMPTZ '2026-11-01 08:00:00+00' + n * INTERVAL '3 hours'
FROM generate_series(1, 200) AS s(n);

INSERT INTO post_media (post_id, media_url, media_type, position)
SELECT id, 'https://example.com/practice/posts/' || id ||
           CASE WHEN id % 10 = 0 THEN '/1.mp4' ELSE '/1.jpg' END,
       CASE WHEN id % 10 = 0 THEN 'video' ELSE 'image' END, 1
FROM posts;

-- Every fourth post is a carousel with a second image.
INSERT INTO post_media (post_id, media_url, media_type, position)
SELECT id, 'https://example.com/practice/posts/' || id || '/2.jpg', 'image', 2
FROM posts WHERE id % 4 = 0;

-- Posts 181-200 have no likes or comments. Like counts vary by post.
INSERT INTO likes (user_id, post_id, created_at)
SELECT u.id, p.id, p.created_at + (u.id + p.id) * INTERVAL '1 minute'
FROM users u CROSS JOIN posts p
WHERE p.id <= 180
  AND (u.id * 17 + p.id * 13) % (3 + p.id % 7) = 0;

INSERT INTO comments (post_id, user_id, body, created_at)
SELECT 1 + ((n * 37) % 180), 1 + ((n * 13) % 48),
       (ARRAY['Love this!', 'Where was this taken?', 'Great photo!',
              'Thanks for sharing.', 'Adding this to my list.',
              'Looks amazing!', 'Keep going!', 'Such a beautiful view.'])
              [1 + ((n - 1) % 8)],
       p.created_at + n * INTERVAL '1 minute'
FROM generate_series(1, 600) AS s(n)
JOIN posts p ON p.id = 1 + ((n * 37) % 180);

-- Rows mean follower_id follows following_id. Users 49-50 are isolated.
INSERT INTO follows (follower_id, following_id, created_at)
SELECT a.id, b.id,
       TIMESTAMPTZ '2026-06-01 10:00:00+00' +
       (a.id * 50 + b.id) * INTERVAL '1 minute'
FROM users a CROSS JOIN users b
WHERE a.id <= 48 AND b.id <= 48 AND a.id <> b.id
  AND (a.id * 7 + b.id * 11) % 8 = 0;

INSERT INTO hashtags (id, name) VALUES
    (1, 'java'), (2, 'coding'), (3, 'travel'), (4, 'photography'),
    (5, 'food'), (6, 'fitness'), (7, 'art'), (8, 'nature'),
    (9, 'toronto'), (10, 'coffee'), (11, 'weekend'), (12, 'learning');

-- Posts 191-200 have no tags; each earlier post has two distinct tags.
INSERT INTO post_hashtags (post_id, hashtag_id)
SELECT id, 1 + ((id - 1) % 12) FROM posts WHERE id <= 190
UNION ALL
SELECT id, 1 + ((id + 4) % 12) FROM posts WHERE id <= 190;

INSERT INTO saved_posts (user_id, post_id, created_at)
SELECT u.id, p.id, p.created_at + u.id * INTERVAL '2 hours'
FROM users u CROSS JOIN posts p
WHERE u.id <= 40 AND p.id <= 150
  AND (u.id * 19 + p.id * 7) % 23 = 0;

-- Explicit seed IDs must advance identity sequences before JDBC inserts.
SELECT setval(pg_get_serial_sequence('users', 'id'), (SELECT max(id) FROM users));
SELECT setval(pg_get_serial_sequence('posts', 'id'), (SELECT max(id) FROM posts));
SELECT setval(pg_get_serial_sequence('hashtags', 'id'), (SELECT max(id) FROM hashtags));

ANALYZE;
