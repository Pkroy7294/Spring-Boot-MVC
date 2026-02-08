<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/fmt" prefix="fmt" %>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Gym Member</title>
</head>
<body>

<h1>All Members</h1>
<p><a href="add">Add Member</a> | <a href="expired">Expired Members</a></p>

<table border="1" cellpadding="6">
    <tr>
        <th>ID</th>
        <th>Name</th>
        <th>Type</th>
        <th>Amount</th>
        <th>Expiry Date</th>
        <th>Actions</th>
    </tr>

    <c:forEach var="m" items="${members}">
        <tr>
            <td>${m.id}</td>
            <td>${m.name}</td>
            <td>${m.membershipType}</td>
            <td>${m.amount}</td>

            <td>
                <fmt:formatDate value="${m.expiryDate}" pattern="yyyy-MM-dd" />
            </td>

            <td>
                <a href="edit/${m.id}">Edit</a> |
                <a href="delete/${m.id}" onclick="return confirm('Delete this member?')">Delete</a>
            </td>
        </tr>
    </c:forEach>

</table>

</body>
</html>
