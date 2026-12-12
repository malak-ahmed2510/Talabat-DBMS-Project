CREATE OR REPLACE VIEW Top_Users AS
SELECT user_id, email, points, preferred_payment_method AS pay_method
FROM users
ORDER BY points DESC
LIMIT 10;

SELECT *
FROM Top_Users;

SELECT pay_method, COUNT(*) AS total
FROM Top_Users
GROUP BY pay_method
ORDER BY total DESC;
