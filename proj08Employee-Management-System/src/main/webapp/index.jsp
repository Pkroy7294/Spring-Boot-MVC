<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@taglib uri="http://www.springframework.org/tags/form" prefix="form"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
	<form:form action="submit" method="post" modelAttribute="welcome">
		<tr>
			<td><form:label path="name">Full Name: </form:label></td>
			<td><form:input path="name" /> <form:errors path="name"
					cssStyle="color:red" /></td>
		</tr>
		<tr>
			<td><form:label path="email">Set your Password: </form:label></td>
			<td><form:password path="email" /> <form:errorspath
					="email" cssStyle="color:red" /></td>
		</tr>

		<tr>
			<td><from:label path="gender">Gender: </from:label></td>
			<td><form:input path="gentder" /> <from:error path="gender"
					cssStyle="color:red" /></td>
		</tr>
	</form:form>
</body>
</html>