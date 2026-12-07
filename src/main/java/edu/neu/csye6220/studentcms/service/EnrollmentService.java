package edu.neu.csye6220.studentcms.service;

import java.time.LocalDate;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import edu.neu.csye6220.studentcms.dao.CourseDao;
import edu.neu.csye6220.studentcms.dao.EnrollmentDao;
import edu.neu.csye6220.studentcms.dao.StudentDao;
import edu.neu.csye6220.studentcms.entity.Course;
import edu.neu.csye6220.studentcms.entity.Enrollment;
import edu.neu.csye6220.studentcms.entity.Student;

@Service
@Transactional
public class EnrollmentService {

    @Autowired
    private EnrollmentDao enrollmentDao;

    @Autowired
    private StudentDao studentDao;

    @Autowired
    private CourseDao courseDao;

    public boolean enrollStudent(Long studentId, Long courseId) {
        Enrollment existing = enrollmentDao.findByStudentIdAndCourseId(studentId, courseId);
        if (existing != null) {
            return false;
        }

        Student student = studentDao.findById(studentId);
        Course course = courseDao.findById(courseId);
        if (student == null || course == null) {
            return false;
        }

        Enrollment enrollment = new Enrollment(student, course, LocalDate.now());
        enrollmentDao.save(enrollment);
        return true;
    }

    public List<Enrollment> getEnrollmentsByStudentId(Long studentId) {
        return enrollmentDao.findByStudentId(studentId);
    }

    public void unenrollStudent(Long enrollmentId) {
        enrollmentDao.deleteById(enrollmentId);
    }
}
