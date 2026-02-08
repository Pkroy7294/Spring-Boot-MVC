<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<html>
<head>
    <title>Movie List</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
</head>
<body class="container mt-4">
    <h2>🎥 Movie Inventory</h2>
    
    <form action="/movies" method="get" class="d-flex my-3 gap-2">
        <input type="text" name="query" class="form-control" placeholder="Search title..." value="${param.query}">
        <button type="submit" class="btn btn-primary">Search</button>
        <a href="/movies" class="btn btn-secondary">Reset</a>
    </form>

    <a href="/movies/add" class="btn btn-success mb-3">Add Movie</a>
    <a href="/" class="btn btn-outline-dark mb-3">Home</a>

    <table class="table table-bordered table-striped">
        <thead class="table-dark">
            <tr>
                <th>ID</th>
                <th>Title</th>
                <th>Genre</th>
                <th>Rating</th>
                <th>Year</th>
                <th>Actions</th>
            </tr>
        </thead>
        <tbody>
            <c:forEach var="movie" items="${movies}">
                <tr>
                    <td>${movie.movieId}</td>
                    <td>${movie.title}</td>
                    <td>${movie.genre}</td>
                    <td>${movie.rating}</td>
                    <td>${movie.releaseYear}</td>
                    <td>
                        <a href="/movies/edit/${movie.movieId}" class="btn btn-warning btn-sm">Edit</a>
                        <a href="/movies/delete/${movie.movieId}" class="btn btn-danger btn-sm" onclick="return confirm('Delete this?')">Delete</a>
                    </td>
                </tr>
            </c:forEach>
            <c:if test="${empty movies}">
                <tr><td colspan="6" class="text-center">No movies found.</td></tr>
            </c:if>
        </tbody>
    </table>
</body>
</html>