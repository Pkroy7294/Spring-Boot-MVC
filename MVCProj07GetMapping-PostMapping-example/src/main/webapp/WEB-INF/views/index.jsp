<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
	<font color='green'>${msg}</font>
	<h2>Fill the form</h2>
	<form action="user" method="post">
		<table>
			<tr>
				<td>Name: <input type="text" name="name"></td>
			<tr>
				<td>Email: <input type="email" name="email"></td>
			<tr>
				<td>M obileNo: <input type="number" name="mobileNon"></td>
			<tr>
		</table>
		<input type="submit">


	</form>
</body>
</html>