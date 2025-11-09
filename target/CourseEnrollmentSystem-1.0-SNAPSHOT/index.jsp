<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Course Enrollment Management System</title>
    <style>
        body { font-family: Arial, sans-serif; margin: 40px; }
        h1 { color: #333; }
        ul { list-style-type: none; padding: 0; }
        li { margin: 10px 0; }
        a { text-decoration: none; color: #007bff; }
        a:hover { text-decoration: underline; }
    </style>
</head>
<body>
    <h1>Welcome to Course Enrollment Management System</h1>
    <p>Manage courses and enrollments efficiently.</p>
    <ul>
        <li><a href="course?action=list">Manage Courses</a></li>
        <li><a href="enrollment?action=list">Manage Enrollments</a></li>
    </ul>
</body>
</html>
