<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form"%>
<html>
<head>
<title>Course Feedback</title>
</head>
<body>
	<form:form  action="submitFeedback" modelAttribute="feedback">
	
		method="post">

		<label>Student Name:</label>
		<form:input path="studentName" />
		<br>
		<br>

		<label>Student CourseName:</label>
		<from:input path="courseName" />
		<br>
		<br>

		<label>Student rating(1-5):</label>
		<from:input path="rating" type="number" min="1" max="5" />
		<br>
		<br>

		<input type="submit" value="submit Feedback">
		<br>
	</form:form>
</body>
</html>