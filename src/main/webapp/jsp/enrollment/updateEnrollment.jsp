<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Update Enrollment</title>
    <style>
        body { font-family: Arial, sans-serif; margin: 40px; }
        form { max-width: 400px; }
        label { display: block; margin-top: 10px; }
        input, select { width: 100%; padding: 8px; margin-top: 5px; }
        button { margin-top: 20px; padding: 10px 20px; background-color: #007bff; color: white; border: none; cursor: pointer; }
        button:hover { background-color: #0056b3; }
        .error { color: red; }
    </style>
</head>
<body>
    <h1>Update Enrollment</h1>
    <c:if test="${not empty error}">
        <p class="error">${error}</p>
    </c:if>
    <form action="enrollment" method="post">
        <input type="hidden" name="action" value="update">
        <input type="hidden" name="id" value="${enrollment.enrollmentId}">

        <label for="studentId">Student ID:</label>
        <input type="number" id="studentId" name="studentId" value="${enrollment.studentId}" required>

        <label for="courseId">Course:</label>
        <select id="courseId" name="courseId" required>
            <option value="">Select a course</option>
            <c:forEach var="course" items="${courses}">
                <option value="${course.courseId}" ${course.courseId == enrollment.course.courseId ? 'selected' : ''}>${course.courseName}</option>
            </c:forEach>
        </select>

        <label for="enrollmentDate">Enrollment Date:</label>
        <input type="date" id="enrollmentDate" name="enrollmentDate" value="${enrollment.enrollmentDate}" required>

        <button type="submit">Update Enrollment</button>
    </form>
    <br>
    <a href="enrollment?action=list">Back to List</a>
</body>
</html>
