<%@ page isErrorPage="true" %>
<html>
<body style="text-align: center; padding-top: 50px; font-family: sans-serif;">
    <h1 style="color: red;">500 - System Error</h1>
    <p>We encountered a technical issue.</p>
    <p><b>Details:</b> ${pageContext.exception.message}</p>
    <a href="/">Go Home</a>
</body>
</html>