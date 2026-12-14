-- Run these individually in Postico's SQL Query view.

-- 1. Browse the newest posts with their authors (one-to-many JOIN).
SELECT p.id, u.username, p.caption, p.location, p.created_at
FROM posts p
JOIN users u ON u.id = p.user_id
ORDER BY p.created_at DESC, p.id DESC
LIMIT 20;

-- 2. Count posts per user, including users with zero posts (LEFT JOIN).
SELECT u.id, u.username, COUNT(p.id) AS post_count
FROM users u
LEFT JOIN posts p ON p.user_id = u.id
GROUP BY u.id, u.username
ORDER BY post_count DESC, u.id;

-- 3. Most liked posts, retaining posts with no likes.
SELECT p.id, p.caption, COUNT(l.user_id) AS like_count
FROM posts p
LEFT JOIN likes l ON l.post_id = p.id
GROUP BY p.id, p.caption
ORDER BY like_count DESC, p.id
LIMIT 10;

-- 4. Accounts that Arvind follows (self-join through follows).
SELECT followed.id, followed.username
FROM follows f
JOIN users follower ON follower.id = f.follower_id
JOIN users followed ON followed.id = f.following_id
WHERE follower.username = 'arvind'
ORDER BY followed.username;

-- 5. Arvind's feed. This learning schema does not enforce privacy access rules.
SELECT p.id, author.username, p.caption, p.created_at
FROM posts p
JOIN users author ON author.id = p.user_id
JOIN follows f ON f.following_id = p.user_id
JOIN users viewer ON viewer.id = f.follower_id
WHERE viewer.username = 'arvind'
ORDER BY p.created_at DESC, p.id DESC;

-- 6. Posts tagged java (many-to-many relationship).
SELECT p.id, u.username, p.caption
FROM posts p
JOIN users u ON u.id = p.user_id
JOIN post_hashtags ph ON ph.post_id = p.id
JOIN hashtags h ON h.id = ph.hashtag_id
WHERE h.name = 'java'
ORDER BY p.id;

-- Practice next:
-- Find users who have never posted (NOT EXISTS).
-- Find posts without likes.
-- Count followers and following for each user, including zero counts.
-- Find posts with at least two media items (GROUP BY / HAVING).
-- Find each user's saved posts.
-- Find the five most-used hashtags.
-- Count likes AND comments per post without multiplying the counts:
-- aggregate each interaction table separately before joining.
-- In a transaction, insert a post and its media, then ROLLBACK.
