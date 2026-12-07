package edu.neu.csye6220.studentcms.dao;

import java.util.List;

import org.hibernate.SessionFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import edu.neu.csye6220.studentcms.entity.Course;

@Repository
@Transactional
public class CourseDaoImpl implements CourseDao {

    @Autowired
    private SessionFactory sessionFactory;

    @Override
    public void save(Course course) {
        sessionFactory.getCurrentSession().persist(course);
    }

    @Override
    public void update(Course course) {
        sessionFactory.getCurrentSession().merge(course);
    }

    @Override
    public Course findById(Long id) {
        return sessionFactory.getCurrentSession().get(Course.class, id);
    }

    @Override
    public List<Course> findAll() {
        return sessionFactory.getCurrentSession()
                .createQuery("FROM Course", Course.class)
                .getResultList();
    }
}