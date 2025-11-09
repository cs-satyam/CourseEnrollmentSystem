<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Delete Course</title>
</head>
<body>
    <h1>Delete Course</h1>
    <p>Are you sure you want to delete this course?</p>
    <form action="course" method="get">
        <input type="hidden" name="action" value="delete">
        <input type="hidden" name="id" value="${param.id}">
        <button type="submit">Yes, Delete</button>
        <a href="course?action=list">Cancel</a>
    </form>
</body>
</html>
