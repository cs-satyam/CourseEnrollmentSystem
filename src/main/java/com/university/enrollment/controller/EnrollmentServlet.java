package com.university.enrollment.controller;

import com.university.enrollment.entity.Enrollment;
import com.university.enrollment.entity.Course;
import com.university.enrollment.service.EnrollmentService;
import com.university.enrollment.service.CourseService;
import jakarta.servlet.*;
import jakarta.servlet.http.*;
import java.io.IOException;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;

public class EnrollmentServlet extends HttpServlet {
    private EnrollmentService enrollmentService = new EnrollmentService();
    private CourseService courseService = new CourseService();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String action = request.getParameter("action");
        if (action == null) action = "list";

        switch (action) {
            case "list":
                listEnrollments(request, response);
                break;
            case "add":
                showAddForm(request, response);
                break;
            case "edit":
                showEditForm(request, response);
                break;
            case "delete":
                deleteEnrollment(request, response);
                break;
            default:
                listEnrollments(request, response);
                break;
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String action = request.getParameter("action");

        if ("add".equals(action)) {
            addEnrollment(request, response);
        } else if ("update".equals(action)) {
            updateEnrollment(request, response);
        }
    }

    private void listEnrollments(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        List<Enrollment> enrollments = enrollmentService.getAllEnrollments();
        request.setAttribute("enrollments", enrollments);
        RequestDispatcher dispatcher = request.getRequestDispatcher("/jsp/enrollment/listEnrollments.jsp");
        dispatcher.forward(request, response);
    }

    private void showAddForm(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        List<Course> courses = courseService.getAllCourses();
        request.setAttribute("courses", courses);
        RequestDispatcher dispatcher = request.getRequestDispatcher("/jsp/enrollment/addEnrollment.jsp");
        dispatcher.forward(request, response);
    }

    private void showEditForm(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        int id = Integer.parseInt(request.getParameter("id"));
        Enrollment enrollment = enrollmentService.getEnrollment(id);
        List<Course> courses = courseService.getAllCourses();
        request.setAttribute("enrollment", enrollment);
        request.setAttribute("courses", courses);
        RequestDispatcher dispatcher = request.getRequestDispatcher("/jsp/enrollment/updateEnrollment.jsp");
        dispatcher.forward(request, response);
    }

    private void addEnrollment(HttpServletRequest request, HttpServletResponse response) throws IOException, ServletException {
        try {
            int studentId = Integer.parseInt(request.getParameter("studentId"));
            int courseId = Integer.parseInt(request.getParameter("courseId"));
            String dateStr = request.getParameter("enrollmentDate");
            SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
            Date enrollmentDate = sdf.parse(dateStr);

            Course course = courseService.getCourse(courseId);
            Enrollment enrollment = new Enrollment(studentId, course, enrollmentDate);
            enrollmentService.saveEnrollment(enrollment);
            response.sendRedirect("enrollment?action=list");
        } catch (Exception e) {
            request.setAttribute("error", e.getMessage());
            showAddForm(request, response);
        }
    }

    private void updateEnrollment(HttpServletRequest request, HttpServletResponse response) throws IOException, ServletException {
        try {
            int id = Integer.parseInt(request.getParameter("id"));
            int studentId = Integer.parseInt(request.getParameter("studentId"));
            int courseId = Integer.parseInt(request.getParameter("courseId"));
            String dateStr = request.getParameter("enrollmentDate");
            SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
            Date enrollmentDate = sdf.parse(dateStr);

            Course course = courseService.getCourse(courseId);
            Enrollment enrollment = enrollmentService.getEnrollment(id);
            enrollment.setStudentId(studentId);
            enrollment.setCourse(course);
            enrollment.setEnrollmentDate(enrollmentDate);
            enrollmentService.updateEnrollment(enrollment);
            response.sendRedirect("enrollment?action=list");
        } catch (Exception e) {
            request.setAttribute("error", e.getMessage());
            showEditForm(request, response);
        }
    }

    private void deleteEnrollment(HttpServletRequest request, HttpServletResponse response) throws IOException {
        int id = Integer.parseInt(request.getParameter("id"));
        enrollmentService.deleteEnrollment(id);
        response.sendRedirect("enrollment?action=list");
    }
}
