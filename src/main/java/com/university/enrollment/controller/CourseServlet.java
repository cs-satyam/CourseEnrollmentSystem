package com.university.enrollment.controller;

import com.university.enrollment.entity.Course;
import com.university.enrollment.service.CourseService;
import jakarta.servlet.*;
import jakarta.servlet.http.*;
import java.io.IOException;
import java.util.List;

public class CourseServlet extends HttpServlet {
    private CourseService courseService = new CourseService();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String action = request.getParameter("action");
        if (action == null) action = "list";

        switch (action) {
            case "list":
                listCourses(request, response);
                break;
            case "add":
                showAddForm(request, response);
                break;
            case "edit":
                showEditForm(request, response);
                break;
            case "delete":
                deleteCourse(request, response);
                break;
            default:
                listCourses(request, response);
                break;
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String action = request.getParameter("action");

        if ("add".equals(action)) {
            addCourse(request, response);
        } else if ("update".equals(action)) {
            updateCourse(request, response);
        }
    }

    private void listCourses(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        List<Course> courses = courseService.getAllCourses();
        request.setAttribute("courses", courses);
        RequestDispatcher dispatcher = request.getRequestDispatcher("/jsp/course/listCourses.jsp");
        dispatcher.forward(request, response);
    }

    private void showAddForm(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        RequestDispatcher dispatcher = request.getRequestDispatcher("/jsp/course/addCourse.jsp");
        dispatcher.forward(request, response);
    }

    private void showEditForm(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        int id = Integer.parseInt(request.getParameter("id"));
        Course course = courseService.getCourse(id);
        request.setAttribute("course", course);
        RequestDispatcher dispatcher = request.getRequestDispatcher("/jsp/course/updateCourse.jsp");
        dispatcher.forward(request, response);
    }

    private void addCourse(HttpServletRequest request, HttpServletResponse response) throws IOException {
        String name = request.getParameter("courseName");
        int credits = Integer.parseInt(request.getParameter("credits"));
        int capacity = Integer.parseInt(request.getParameter("capacity"));

        Course course = new Course(name, credits, capacity);
        courseService.saveCourse(course);
        response.sendRedirect("course?action=list");
    }

    private void updateCourse(HttpServletRequest request, HttpServletResponse response) throws IOException {
        int id = Integer.parseInt(request.getParameter("id"));
        String name = request.getParameter("courseName");
        int credits = Integer.parseInt(request.getParameter("credits"));
        int capacity = Integer.parseInt(request.getParameter("capacity"));

        Course course = courseService.getCourse(id);
        course.setCourseName(name);
        course.setCredits(credits);
        course.setCapacity(capacity);
        courseService.updateCourse(course);
        response.sendRedirect("course?action=list");
    }

    private void deleteCourse(HttpServletRequest request, HttpServletResponse response) throws IOException {
        int id = Integer.parseInt(request.getParameter("id"));
        courseService.deleteCourse(id);
        response.sendRedirect("course?action=list");
    }
}
