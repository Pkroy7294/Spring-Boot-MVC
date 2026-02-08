<%@ taglib uri="http://www.springframework.org/tags/form" prefix="form" %>

<!DOCTYPE html>
<html>
<head>
    <title>Student Form</title>

    <link 
        href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css" 
        rel="stylesheet">

</head>
<body class="bg-light">

<div class="container mt-5">
    <div class="col-md-6 offset-md-3">

        <div class="card shadow">
            <div class="card-header bg-primary text-white">
                <h4 class="text-center">Student Registration</h4>
            </div>

            <div class="card-body">

                <h5 class="text-success">${msg}</h5>

                <form:form modelAttribute="userForm" action="/save" method="post">

                    <!-- Name -->
                    <div class="mb-3">
                        <label class="form-label">Name</label>
                        <form:input path="name" class="form-control"/>
                    </div>

                    <!-- Email -->
                    <div class="mb-3">
                        <label class="form-label">Email</label>
                        <form:input path="email" class="form-control"/>
                    </div>

                    <!-- Gender -->
                    <div class="mb-3">
                        <label class="form-label">Gender</label><br>

                        <div class="form-check form-check-inline">
                            <form:radiobutton path="gender" value="Male" class="form-check-input"/>
                            <label class="form-check-label">Male</label>
                        </div>

                        <div class="form-check form-check-inline">
                            <form:radiobutton path="gender" value="Female" class="form-check-input"/>
                            <label class="form-check-label">Female</label>
                        </div>
                    </div>

                    <!-- Dropdown: Course -->
                    <div class="mb-3">
                        <label class="form-label">Course</label>
                        <form:select path="course" class="form-select">
                            <form:option value="">-- Select Course --</form:option>
                            <form:option value="Java">Java</form:option>
                            <form:option value="Python">Python</form:option>
                            <form:option value="Spring Boot">Spring Boot</form:option>
                            <form:option value="React JS">React JS</form:option>
                            <form:option value="AWS Cloud">AWS Cloud</form:option>
                        </form:select>
                    </div>

                    <!-- Checkbox: Timings -->
                    <div class="mb-3">
                        <label class="form-label">Timings</label><br>

                        <div class="form-check">
                            <form:checkbox path="timings" value="Morning" class="form-check-input"/>
                            <label class="form-check-label">Morning</label>
                        </div>

                        <div class="form-check">
                            <form:checkbox path="timings" value="Evening" class="form-check-input"/>
                            <label class="form-check-label">Evening</label>
                        </div>

                        <div class="form-check">
                            <form:checkbox path="timings" value="Weekend" class="form-check-input"/>
                            <label class="form-check-label">Weekend</label>
                        </div>
                    </div>

                    <!-- Submit Button -->
                    <button type="submit" class="btn btn-primary w-100">
                        Submit
                    </button>

                </form:form>

            </div>
        </div>

    </div>
</div>

</body>
</html>


