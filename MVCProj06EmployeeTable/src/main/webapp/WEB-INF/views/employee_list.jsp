<html>
<head><title>Employee List</title></head>
<body>

<h2>Employee Records</h2>

<a href="add">Add Employee</a>

<table border="1" cellpadding="8">
<tr>
    <th>ID</th><th>Name</th><th>Email</th><th>Salary</th><th>Action</th>
</tr>

<c:forEach items="${employees}" var="e">
<tr>
    <td>${e.id}</td>
    <td>${e.name}</td>
    <td>${e.email}</td>
    <td>${e.salary}</td>
    <td>
        <a href="edit/${e.id}">Edit</a> |
        <a href="delete/${e.id}">Delete</a>
    </td>
</tr>
</c:forEach>

</table>

</body>
</html>
