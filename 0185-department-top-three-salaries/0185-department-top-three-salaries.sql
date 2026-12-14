# Write your MySQL query statement below
SELECT d.name AS Department,
        e1.name AS Employee,
        e1.salary AS Salary
From Employee e1 Inner Join Department d
ON e1.departmentID = d.id
where 3 > (
    Select Count(DISTINCT (e2.Salary))
    From Employee e2
    Where e2.Salary  > e1.Salary AND
    e1.DepartmentId = e2.DepartmentId
)

