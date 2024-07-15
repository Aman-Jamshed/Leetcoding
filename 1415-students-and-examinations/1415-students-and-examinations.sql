-- # Write your MySQL query statement below
-- select Count(student_id), student_name, subject_name from (select * from Students as s INNER JOIN Examinations as e using(student_id)) as temp Group BY student_id; 

-- select student_id, student_name, subject_name , COUNT(student_id) AS attended_exams from (select * from Students as s Left JOIN Examinations as e using(student_id)) as temp
--  GROUP BY s.student_id, s.student_name, e.subject_name
-- ORDER BY s.student_id, e.subject_name;

SELECT S.student_id, S.student_name, SUB.subject_name, 

count(E.subject_name) AS attended_exams FROM Students S CROSS JOIN 

Subjects SUB LEFT OUTER JOIN Examinations E ON 

S.student_id = E.student_id AND SUB.subject_name = E.subject_name  

GROUP BY S.student_id, S.student_name,SUB.subject_name ORDER BY 

S.student_id, SUB.subject_name;