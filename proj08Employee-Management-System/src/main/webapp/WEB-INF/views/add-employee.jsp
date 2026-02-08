<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<html>
<body>
    <h2>Add New Employee</h2>
    <form:form action="save" modelAttribute="employee" method="POST">
        Name: <form:input path="name" /><br/>
        Department: <form:input path="department" /><br/>
        Salary: <form:input path="salary" /><br/>
        Designation: <form:input path="designation" /><br/>
        <input type="submit" value="Save" />
    </form:form>
</body>
</html>