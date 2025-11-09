package com.university.enrollment.dao;

import com.university.enrollment.config.HibernateUtil;
import com.university.enrollment.entity.Enrollment;
import org.hibernate.Session;
import org.hibernate.Transaction;
import java.util.List;

public class EnrollmentDAO {
    public void saveEnrollment(Enrollment enrollment) {
        Transaction transaction = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            transaction = session.beginTransaction();
            session.save(enrollment);
            transaction.commit();
        } catch (Exception e) {
            if (transaction != null) {
                transaction.rollback();
            }
            e.printStackTrace();
        }
    }

    public Enrollment getEnrollment(int id) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.createQuery("from Enrollment e join fetch e.course where e.enrollmentId = :id", Enrollment.class)
                    .setParameter("id", id)
                    .uniqueResult();
        }
    }

    public List<Enrollment> getAllEnrollments() {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.createQuery("from Enrollment e join fetch e.course", Enrollment.class).list();
        }
    }

    public void updateEnrollment(Enrollment enrollment) {
        Transaction transaction = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            transaction = session.beginTransaction();
            session.update(enrollment);
            transaction.commit();
        } catch (Exception e) {
            if (transaction != null) {
                transaction.rollback();
            }
            e.printStackTrace();
        }
    }

    public void deleteEnrollment(int id) {
        Transaction transaction = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            transaction = session.beginTransaction();
            Enrollment enrollment = session.get(Enrollment.class, id);
            if (enrollment != null) {
                session.delete(enrollment);
            }
            transaction.commit();
        } catch (Exception e) {
            if (transaction != null) {
                transaction.rollback();
            }
            e.printStackTrace();
        }
    }

    public List<Enrollment> getEnrollmentsByCourse(int courseId) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.createQuery("from Enrollment where course.courseId = :courseId", Enrollment.class)
                    .setParameter("courseId", courseId)
                    .list();
        }
    }
}
