# Write your MySQL query statement below
SELECT S1.id, 
CASE WHEN
S2.student IS NULL THEN S1.student
ELSE S2.Student END
as student 
FROM 
Seat S1 LEFT JOIN Seat S2 
ON (S1.id % 2 != 0 AND S1.id + 1 = S2.id ) || (S1.id % 2  = 0 AND S1.id-1 = S2.id)