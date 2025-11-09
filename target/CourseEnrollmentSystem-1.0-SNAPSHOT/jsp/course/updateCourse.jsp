<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Update Course</title>
    <style>
        body { font-family: Arial, sans-serif; margin: 40px; }
        form { max-width: 400px; }
        label { display: block; margin-top: 10px; }
        input { width: 100%; padding: 8px; margin-top: 5px; }
        button { margin-top: 20px; padding: 10px 20px; background-color: #007bff; color: white; border: none; cursor: pointer; }
        button:hover { background-color: #0056b3; }
    </style>
</head>
<body>
    <h1>Update Course</h1>
    <form action="course" method="post">
        <input type="hidden" name="action" value="update">
        <input type="hidden" name="id" value="${course.courseId}">

        <label for="courseName">Course Name:</label>
        <input type="text" id="courseName" name="courseName" value="${course.courseName}" required>

        <label for="credits">Credits:</label>
        <input type="number" id="credits" name="credits" value="${course.credits}" required>

        <label for="capacity">Capacity:</label>
        <input type="number" id="capacity" name="capacity" value="${course.capacity}" required>

        <button type="submit">Update Course</button>
    </form>
    <br>
    <a href="course?action=list">Back to List</a>
</body>
</html>
