<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <title>Login - Laboratory Management</title>
    <link rel="stylesheet" href="<%=request.getContextPath()%>/css/style.css">
</head>
<body class="auth-body">
<main class="auth-layout">
    <section class="auth-card">
        <div class="auth-header">
            <div class="brand-mark">LE</div>
            <div>
                <p class="eyebrow">College Laboratory</p>
                <h1>Sign in</h1>
            </div>
        </div>
        <% if (request.getAttribute("errorMessage") != null) { %>
            <div class="alert alert-error"><%=request.getAttribute("errorMessage")%></div>
        <% } %>
        <%
            Object success = session.getAttribute("registrationSuccess");
            if (success != null) {
        %>
            <div class="alert alert-success"><%=success%></div>
        <%
                session.removeAttribute("registrationSuccess");
            }
        %>
        <form method="post" action="<%=request.getContextPath()%>/login">
            <label for="email">Email address</label>
            <input id="email" name="email" type="email" maxlength="100"
                   autocomplete="username" required>
            <label for="password">Password</label>
            <input id="password" name="password" type="password"
                   autocomplete="current-password" required>
            <button class="primary-button" type="submit">Sign in</button>
        </form>
        <p class="auth-link">New account?
            <a href="<%=request.getContextPath()%>/register">Create a registration</a>
        </p>
    </section>
</main>
</body>
</html>
