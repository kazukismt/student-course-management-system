package edu.neu.csye6220.studentcms.dao;

import java.util.List;

import org.hibernate.SessionFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import edu.neu.csye6220.studentcms.entity.Assignment;

@Repository
@Transactional
public class AssignmentDaoImpl implements AssignmentDao {

    @Autowired
    private SessionFactory sessionFactory;

    @Override
    public void save(Assignment assignment) {
        sessionFactory.getCurrentSession().persist(assignment);
    }

    @Override
    public void update(Assignment assignment) {
        sessionFactory.getCurrentSession().merge(assignment);
    }

    @Override
    public Assignment findById(Long id) {
        return sessionFactory.getCurrentSession().get(Assignment.class, id);
    }

    @Override
    public List<Assignment> findByCourseId(Long courseId) {
        String hql = "FROM Assignment a WHERE a.course.id = :courseId";
        return sessionFactory.getCurrentSession()
                .createQuery(hql, Assignment.class)
                .setParameter("courseId", courseId)
                .getResultList();
    }
}