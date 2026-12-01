<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="java.util.List" %>
<%@ page import="com.lab.model.Department" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <title>Registration - Laboratory Management</title>
    <link rel="stylesheet" href="<%=request.getContextPath()%>/css/style.css">
</head>
<body class="auth-body">
<main class="auth-layout wide">
    <section class="auth-card">
        <div class="auth-header">
            <div class="brand-mark">LE</div>
            <div>
                <p class="eyebrow">College Laboratory</p>
                <h1>Create account</h1>
            </div>
        </div>
        <% if (request.getAttribute("errorMessage") != null) { %>
            <div class="alert alert-error"><%=request.getAttribute("errorMessage")%></div>
        <% } %>
        <form method="post" action="<%=request.getContextPath()%>/register">
            <div class="form-grid">
                <div>
                    <label for="fullName">Full name</label>
                    <input id="fullName" name="fullName" maxlength="100" required>
                </div>
                <div>
                    <label for="email">Email address</label>
                    <input id="email" name="email" type="email" maxlength="100" required>
                </div>
                <div>
                    <label for="password">Password</label>
                    <input id="password" name="password" type="password"
                           minlength="8" autocomplete="new-password" required>
                </div>
                <div>
                    <label for="confirmPassword">Confirm password</label>
                    <input id="confirmPassword" name="confirmPassword" type="password"
                           minlength="8" autocomplete="new-password" required>
                </div>
                <div>
                    <label for="phone">Phone</label>
                    <input id="phone" name="phone" maxlength="15">
                </div>
                <div>
                    <label for="departmentId">Department</label>
                    <select id="departmentId" name="departmentId" required>
                        <option value="">Select department</option>
                        <%
                            List<Department> departments =
                                (List<Department>) request.getAttribute("departments");
                            if (departments != null) {
                                for (Department department : departments) {
                        %>
                            <option value="<%=department.getDepartmentId()%>">
                                <%=department.getDepartmentName()%>
                            </option>
                        <%
                                }
                            }
                        %>
                    </select>
                </div>
                <div>
                    <label for="userType">User type</label>
                    <select id="userType" name="userType" required>
                        <option value="">Select role</option>
                        <option value="STUDENT">Student</option>
                        <option value="STAFF">Staff</option>
                    </select>
                </div>
            </div>
            <div id="studentFields" class="role-fields hidden">
                <h2>Student details</h2>
                <div class="form-grid">
                    <div>
                        <label for="enrollmentNo">Enrollment number</label>
                        <input id="enrollmentNo" name="enrollmentNo" maxlength="20">
                    </div>
                    <div>
                        <label for="course">Course</label>
                        <input id="course" name="course" maxlength="50">
                    </div>
                    <div>
                        <label for="semester">Semester</label>
                        <input id="semester" name="semester" type="number" min="1" max="12">
                    </div>
                </div>
            </div>
            <div id="staffFields" class="role-fields hidden">
                <h2>Staff details</h2>
                <div class="form-grid">
                    <div>
                        <label for="employeeId">Employee ID</label>
                        <input id="employeeId" name="employeeId" maxlength="20">
                    </div>
                    <div>
                        <label for="designation">Designation</label>
                        <input id="designation" name="designation" maxlength="50">
                    </div>
                </div>
            </div>
            <button class="primary-button" type="submit">Create account</button>
        </form>
        <p class="auth-link">Already registered?
            <a href="<%=request.getContextPath()%>/login">Sign in</a>
        </p>
    </section>
</main>
<script src="<%=request.getContextPath()%>/js/register.js"></script>
</body>
</html>
