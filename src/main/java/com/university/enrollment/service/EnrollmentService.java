package com.university.enrollment.service;

import com.university.enrollment.dao.EnrollmentDAO;
import com.university.enrollment.entity.Enrollment;
import com.university.enrollment.entity.Course;
import java.util.List;

public class EnrollmentService {
    private EnrollmentDAO enrollmentDAO = new EnrollmentDAO();

    public void saveEnrollment(Enrollment enrollment) throws Exception {
        // Capacity validation
        Course course = enrollment.getCourse();
        List<Enrollment> existingEnrollments = enrollmentDAO.getEnrollmentsByCourse(course.getCourseId());
        if (existingEnrollments.size() >= course.getCapacity()) {
            throw new Exception("Course capacity exceeded. Cannot enroll more students.");
        }
        enrollmentDAO.saveEnrollment(enrollment);
    }

    public Enrollment getEnrollment(int id) {
        return enrollmentDAO.getEnrollment(id);
    }

    public List<Enrollment> getAllEnrollments() {
        return enrollmentDAO.getAllEnrollments();
    }

    public void updateEnrollment(Enrollment enrollment) throws Exception {
        // Capacity validation for update (if course changed)
        Course course = enrollment.getCourse();
        List<Enrollment> existingEnrollments = enrollmentDAO.getEnrollmentsByCourse(course.getCourseId());
        // Exclude current enrollment if updating
        long count = existingEnrollments.stream()
                .filter(e -> e.getEnrollmentId() != enrollment.getEnrollmentId())
                .count();
        if (count >= course.getCapacity()) {
            throw new Exception("Course capacity exceeded. Cannot update enrollment.");
        }
        enrollmentDAO.updateEnrollment(enrollment);
    }

    public void deleteEnrollment(int id) {
        enrollmentDAO.deleteEnrollment(id);
    }
}
