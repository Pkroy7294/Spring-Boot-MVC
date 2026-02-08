<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<!DOCTYPE html>
<html>
<head>
    <title>Movie Form</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
    <style>.text-danger { font-size: 0.9em; }</style>
</head>
<body class="container mt-5">
    <div class="card p-4 mx-auto" style="max-width: 600px;">
        <h3>${movie.movieId > 0 ? 'Edit' : 'Add'} Movie</h3>
        <hr>
        <form:form method="post" action="/movies/save" modelAttribute="movie">
            <form:hidden path="movieId"/>

            <div class="mb-3">
                <label>Title</label>
                <form:input path="title" class="form-control" />
                <form:errors path="title" cssClass="text-danger"/>
            </div>

            <div class="mb-3">
                <label>Genre</label>
                <form:input path="genre" class="form-control" />
                <form:errors path="genre" cssClass="text-danger"/>
            </div>

            <div class="mb-3">
                <label>Rating (1-10)</label>
                <form:input path="rating" type="number" step="0.1" class="form-control" />
                <form:errors path="rating" cssClass="text-danger"/>
            </div>

            <div class="mb-3">
                <label>Release Year</label>
                <form:input path="releaseYear" type="number" class="form-control" />
                <form:errors path="releaseYear" cssClass="text-danger"/>
            </div>

            <button type="submit" class="btn btn-success">Save</button>
            <a href="/movies" class="btn btn-secondary">Cancel</a>
        </form:form>
    </div>
</body>
</html>