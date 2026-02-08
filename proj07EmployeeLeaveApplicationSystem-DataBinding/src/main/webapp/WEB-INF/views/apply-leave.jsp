<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form"%>

<html>
<head>
<title>Apply Leave</title>
</head>
<body>

	<h2>Employee Leave Application</h2>

	<form:form action="submitLeave" modelAttribute="leave" method="post">

		<label>Employee Name:</label>
		<form:input path="employeeName" />
		<br>
		<br>

		<label>Leave Type:</label>
		<form:select path="leaveType">
			<form:option value="Sick">Sick</form:option>
			<form:option value="Casual">Casual</form:option>
			<form:option value="Paid">Paid</form:option>
		</form:select>
		<br>
		<br>

		<label>From Date:</label>
		<form:input type="date" path="fromDate" />
		<br>
		<br>

		<label>To Date:</label>
		<form:input type="date" path="toDate" />
		<br>
		<br>

		<label>Reason:</label>
		<br>
		<form:textarea path="reason" rows="4" cols="30" />
		<br>
		<br>

		<input type="submit" value="Apply Leave">

	</form:form>

</body>
</html>
