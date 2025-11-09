<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>List Enrollments</title>
    <style>
        body { font-family: Arial, sans-serif; margin: 40px; }
        table { width: 100%; border-collapse: collapse; }
        th, td { border: 1px solid #ddd; padding: 8px; text-align: left; }
        th { background-color: #f2f2f2; }
        a { text-decoration: none; color: #007bff; }
        a:hover { text-decoration: underline; }
    </style>
</head>
<body>
    <h1>List of Enrollments</h1>
    <a href="enrollment?action=add">Add New Enrollment</a>
    <table>
        <tr>
            <th>ID</th>
            <th>Student ID</th>
            <th>Course Name</th>
            <th>Enrollment Date</th>
            <th>Actions</th>
        </tr>
        <c:forEach var="enrollment" items="${enrollments}">
            <tr>
                <td>${enrollment.enrollmentId}</td>
                <td>${enrollment.studentId}</td>
                <td>${enrollment.course.courseName}</td>
                <td>${enrollment.enrollmentDate}</td>
                <td>
                    <a href="enrollment?action=edit&id=${enrollment.enrollmentId}">Edit</a> |
                    <a href="enrollment?action=delete&id=${enrollment.enrollmentId}" onclick="return confirm('Are you sure?')">Delete</a>
                </td>
            </tr>
        </c:forEach>
    </table>
    <br>
    <a href="../index.jsp">Back to Home</a>
</body>
</html>
