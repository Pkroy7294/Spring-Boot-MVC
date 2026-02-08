<html>
<body>
<h2>Edit Employee</h2>

<form action="/update" method="post">

    <input type="hidden" name="id" value="${emp.id}" />

    Name: <input type="text" name="name" value="${emp.name}"><br><br>
    Email: <input type="text" name="email" value="${emp.email}"><br><br>
    Salary: <input type="number" name="salary" value="${emp.salary}"><br><br>

    <input type="submit" value="Update">
</form>

</body>
</html>
