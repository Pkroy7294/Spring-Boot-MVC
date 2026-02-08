<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>

<html>
<head>
<title>Add / Edit Member</title>
</head>
<body>

<h2>${member.id == null ? 'Add New Member' : 'Update Member'}</h2>

<form action="save" method="post">

	<input type="hidden" name="id" value="${member.id}" />

	Name:  
	<input type="text" name="name" value="${member.name}" />
	<br><br>

	Membership Type:  
	<input type="text" name="membershipType" value="${member.membershipType}" />
	<br><br>

	Amount:  
	<input type="number" step="0.01" name="amount" value="${member.amount}" />
	<br><br>

	Expiry Date:  
	<input type="date" name="expiryDate" value="${member.expiryDate}" />
	<br><br>

	<input type="submit" value="Save" />

</form>

<br>
<a href="/list">Back</a>

</body>
</html>
