<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<html>
<head>
<title>Employee List</title>
</head>
<body>
	<h2>Employee List</h2>
	<a href="/employee/add">Add New Employee</a>
	<table border="1">
		<tr>
			<th>ID</th>
			<th>Name</th>
			<th>Department</th>
			<th>Salary</th>
			<th>Designation</th>
			<th>Actions</th>
		</tr>
		<c:forEach var="tempEmp" items="${employees}">
			<tr>
				<td>${tempEmp.id}</td>
				<td>${tempEmp.name}</td>
				<td>${tempEmp.department}</td>
				<td>${tempEmp.salary}</td>
				<td>${tempEmp.designation}</td>
				<td><a href="/employee/edit/${tempEmp.id}">Edit</a> | <a
					href="/employee/delete/${tempEmp.id}"
					onclick="return confirm('Are you sure?')">Delete</a></td>
			</tr>
		</c:forEach>
	</table>
</body>
</html>