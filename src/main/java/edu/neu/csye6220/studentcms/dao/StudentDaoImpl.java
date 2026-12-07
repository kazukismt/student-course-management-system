package edu.neu.csye6220.studentcms.dao;

import java.util.List;

import org.hibernate.SessionFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import edu.neu.csye6220.studentcms.entity.Student;

@Repository
@Transactional
public class StudentDaoImpl implements StudentDao {

    @Autowired
    private SessionFactory sessionFactory;

    @Override
    public void save(Student student) {
        sessionFactory.getCurrentSession().persist(student);
    }

    @Override
    public void update(Student student) {
        sessionFactory.getCurrentSession().merge(student);
    }

    @Override
    public Student findById(Long id) {
        return sessionFactory.getCurrentSession().get(Student.class, id);
    }

    @Override
    public Student findByEmail(String email) {
        String hql = "FROM Student s WHERE s.email = :email";
        return sessionFactory.getCurrentSession()
                .createQuery(hql, Student.class)
                .setParameter("email", email)
                .uniqueResult();
    }

    @Override
    public List<Student> findAll() {
        return sessionFactory.getCurrentSession()
                .createQuery("FROM Student", Student.class)
                .getResultList();
    }
}