<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form"%>
<html>
<body>
	<h2>Update Employee</h2>
	<form:form action="/employee/update" modelAttribute="employee"
		method="POST">
		<form:hidden path="id" />
        
        Name: <form:input path="name" />
		<br />
        Department: <form:input path="department" />
		<br />
        Salary: <form:input path="salary" />
		<br />
        Designation: <form:input path="designation" />
		<br />
		<input type="submit" value="Update" />
	</form:form>
</body>
</html>