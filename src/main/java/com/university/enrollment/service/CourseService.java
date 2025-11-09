package com.university.enrollment.service;

import com.university.enrollment.dao.CourseDAO;
import com.university.enrollment.entity.Course;
import java.util.List;

public class CourseService {
    private CourseDAO courseDAO = new CourseDAO();

    public void saveCourse(Course course) {
        courseDAO.saveCourse(course);
    }

    public Course getCourse(int id) {
        return courseDAO.getCourse(id);
    }

    public List<Course> getAllCourses() {
        return courseDAO.getAllCourses();
    }

    public void updateCourse(Course course) {
        courseDAO.updateCourse(course);
    }

    public void deleteCourse(int id) {
        courseDAO.deleteCourse(id);
    }
}
