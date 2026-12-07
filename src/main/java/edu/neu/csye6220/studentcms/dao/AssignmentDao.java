package edu.neu.csye6220.studentcms.dao;

import java.util.List;

import edu.neu.csye6220.studentcms.entity.Assignment;

public interface AssignmentDao {

    void save(Assignment assignment);

    void update(Assignment assignment);

    Assignment findById(Long id);

    List<Assignment> findByCourseId(Long courseId);
}