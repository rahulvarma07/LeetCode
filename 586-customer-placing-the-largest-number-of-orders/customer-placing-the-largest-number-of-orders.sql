# Write your MySQL query statement below
SELECT customer_number FROM Orders
GROUP BY customer_number 
HAVING COUNT(*) = (
    SELECT MAX(cnt_customers) 
    FROM (
        SELECT COUNT(*) AS cnt_customers
        FROM Orders 
        GROUP BY customer_number
    ) As t
)