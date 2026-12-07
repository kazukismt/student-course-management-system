package edu.neu.csye6220.studentcms.dao;

import java.util.List;

import org.hibernate.SessionFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import edu.neu.csye6220.studentcms.entity.Enrollment;

@Repository
@Transactional
public class EnrollmentDaoImpl implements EnrollmentDao {

    @Autowired
    private SessionFactory sessionFactory;

    @Override
    public void save(Enrollment enrollment) {
        sessionFactory.getCurrentSession().persist(enrollment);
    }

    @Override
    public void update(Enrollment enrollment) {
        sessionFactory.getCurrentSession().merge(enrollment);
    }

    @Override
    public Enrollment findById(Long id) {
        return sessionFactory.getCurrentSession().get(Enrollment.class, id);
    }

    @Override
    public List<Enrollment> findByStudentId(Long studentId) {
        String hql = "FROM Enrollment e WHERE e.student.id = :studentId";
        return sessionFactory.getCurrentSession()
                .createQuery(hql, Enrollment.class)
                .setParameter("studentId", studentId)
                .getResultList();
    }

    @Override
    public Enrollment findByStudentIdAndCourseId(Long studentId, Long courseId) {
        String hql = "FROM Enrollment e WHERE e.student.id = :studentId AND e.course.id = :courseId";
        return sessionFactory.getCurrentSession()
                .createQuery(hql, Enrollment.class)
                .setParameter("studentId", studentId)
                .setParameter("courseId", courseId)
                .uniqueResult();
    }

    @Override
    public void deleteById(Long id) {
        Enrollment enrollment = sessionFactory.getCurrentSession().get(Enrollment.class, id);
        if (enrollment != null) {
            sessionFactory.getCurrentSession().remove(enrollment);
        }
    }
}