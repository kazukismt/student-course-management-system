package edu.neu.csye6220.studentcms.dao;

import java.util.List;

import edu.neu.csye6220.studentcms.entity.Student;

public interface StudentDao {

    void save(Student student);

    void update(Student student);

    Student findById(Long id);

    Student findByEmail(String email);

    List<Student> findAll();
}