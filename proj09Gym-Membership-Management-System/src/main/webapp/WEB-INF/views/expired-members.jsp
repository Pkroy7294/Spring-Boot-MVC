<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>

<html>
<head>
<title>Expired Members</title>
</head>
<body>

<h2>Expired Members</h2>

<a href="list">Back to All Members</a>
<br><br>

<table border="1" cellpadding="10">
	<tr>
		<th>ID</th>
		<th>Name</th>
		<th>Membership Type</th>
		<th>Amount</th>
		<th>Expiry Date</th>
	</tr>

	<c:forEach var="m" items="${expiredMembers}">
		<tr>
			<td>${m.id}</td>
			<td>${m.name}</td>
			<td>${m.membershipType}</td>
			<td>${m.amount}</td>
			<td>${m.expiryDate}</td>
		</tr>
	</c:forEach>
</table>

</body>
</html>
