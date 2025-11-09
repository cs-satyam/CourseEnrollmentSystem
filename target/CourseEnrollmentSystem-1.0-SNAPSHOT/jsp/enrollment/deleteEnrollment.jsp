<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Delete Enrollment</title>
</head>
<body>
    <h1>Delete Enrollment</h1>
    <p>Are you sure you want to delete this enrollment?</p>
    <form action="enrollment" method="get">
        <input type="hidden" name="action" value="delete">
        <input type="hidden" name="id" value="${param.id}">
        <button type="submit">Yes, Delete</button>
        <a href="enrollment?action=list">Cancel</a>
    </form>
</body>
</html>
