<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <title>Dashboard - Laboratory Management</title>
    <link rel="stylesheet" href="<%=request.getContextPath()%>/css/style.css">
</head>
<body>
<div class="app-shell">
    <aside class="sidebar">
        <div class="sidebar-brand">
            <div class="brand-mark">LE</div>
            <div>
                <strong>Lab Management</strong>
                <span>College Portal</span>
            </div>
        </div>
        <nav class="sidebar-nav">
            <a class="active" href="<%=request.getContextPath()%>/dashboard">Dashboard</a>
            <a href="#" aria-disabled="true">Departments</a>
            <a href="#" aria-disabled="true">Laboratories</a>
            <a href="#" aria-disabled="true">Equipment</a>
            <a href="#" aria-disabled="true">Issue / Return</a>
        </nav>
        <a class="logout-link" href="<%=request.getContextPath()%>/logout">Logout</a>
    </aside>
    <main class="main-content">
        <header class="page-header">
            <div>
                <p class="eyebrow">Welcome back</p>
                <h1><%=session.getAttribute("fullName")%></h1>
            </div>
            <span class="role-badge"><%=session.getAttribute("userType")%></span>
        </header>
        <section class="dashboard-grid">
            <article class="metric-card"><span>Departments</span><strong>Database</strong><p>Department records</p></article>
            <article class="metric-card"><span>Laboratories</span><strong>Schema</strong><p>LAB module pending</p></article>
            <article class="metric-card"><span>Equipment</span><strong>Schema</strong><p>Equipment module pending</p></article>
            <article class="metric-card"><span>Transactions</span><strong>Protected</strong><p>ISSUE_RETURN module pending</p></article>
        </section>
    </main>
</div>
</body>
</html>
