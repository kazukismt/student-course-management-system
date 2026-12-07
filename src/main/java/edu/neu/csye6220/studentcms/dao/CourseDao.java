package edu.neu.csye6220.studentcms.dao;

import java.util.List;

import edu.neu.csye6220.studentcms.entity.Course;

public interface CourseDao {

    void save(Course course);

    void update(Course course);

    Course findById(Long id);

    List<Course> findAll();
}