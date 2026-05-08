DROP TABLE IF EXISTS transactions;
DROP TABLE IF EXISTS customers;

CREATE TABLE customers (
    customer_id VARCHAR(20) PRIMARY KEY,
    customer_name VARCHAR(100) NOT NULL
);

CREATE TABLE transactions (
    transaction_id BIGINT PRIMARY KEY,
    customer_id VARCHAR(20) NOT NULL,
    purchase_date DATE NOT NULL,
    amount DECIMAL(10, 2) NOT NULL,
    CONSTRAINT fk_transactions_customer
        FOREIGN KEY (customer_id)
        REFERENCES customers (customer_id)
);

INSERT INTO customers (customer_id, customer_name) VALUES
('C001', 'Ava Johnson'),
('C002', 'Ben Miller'),
('C003', 'Chloe Patel');

INSERT INTO transactions (transaction_id, customer_id, purchase_date, amount) VALUES
(1, 'C001', DATE '2026-01-05', 120.00),
(2, 'C001', DATE '2026-01-21', 75.25),
(3, 'C001', DATE '2026-02-10', 55.00),
(4, 'C001', DATE '2026-03-18', 200.00),

(5, 'C002', DATE '2026-01-02', 49.99),
(6, 'C002', DATE '2026-02-14', 100.00),
(7, 'C002', DATE '2026-02-22', 130.00),
(8, 'C002', DATE '2026-03-11', 80.00),

(9, 'C003', DATE '2026-01-09', 250.00),
(10, 'C003', DATE '2026-02-03', 51.00),
(11, 'C003', DATE '2026-03-27', 110.50),
(12, 'C003', DATE '2026-03-30', 45.00);

-- Monthly and total reward summary.
-- Whole dollars are used for point calculation; cents are truncated.
WITH transaction_rewards AS (
    SELECT
        c.customer_id,
        c.customer_name,
        EXTRACT(YEAR FROM t.purchase_date) AS reward_year,
        EXTRACT(MONTH FROM t.purchase_date) AS reward_month,
        CASE
            WHEN FLOOR(t.amount) <= 50 THEN 0
            WHEN FLOOR(t.amount) <= 100 THEN FLOOR(t.amount) - 50
            ELSE 50 + ((FLOOR(t.amount) - 100) * 2)
        END AS points
    FROM transactions t
    JOIN customers c ON c.customer_id = t.customer_id
),
monthly_rewards AS (
    SELECT
        customer_id,
        customer_name,
        reward_year,
        reward_month,
        SUM(points) AS monthly_points
    FROM transaction_rewards
    GROUP BY customer_id, customer_name, reward_year, reward_month
)
SELECT
    customer_id,
    customer_name,
    reward_year,
    reward_month,
    monthly_points,
    SUM(monthly_points) OVER (PARTITION BY customer_id) AS total_points
FROM monthly_rewards
ORDER BY customer_id, reward_year, reward_month;
