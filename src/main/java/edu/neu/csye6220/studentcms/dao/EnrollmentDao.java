package edu.neu.csye6220.studentcms.dao;

import java.util.List;

import edu.neu.csye6220.studentcms.entity.Enrollment;

public interface EnrollmentDao {

    void save(Enrollment enrollment);

    void update(Enrollment enrollment);

    Enrollment findById(Long id);

    List<Enrollment> findByStudentId(Long studentId);

    Enrollment findByStudentIdAndCourseId(Long studentId, Long courseId);

    void deleteById(Long id);
}