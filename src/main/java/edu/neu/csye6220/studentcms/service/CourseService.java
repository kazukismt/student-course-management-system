package edu.neu.csye6220.studentcms.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import edu.neu.csye6220.studentcms.dao.CourseDao;
import edu.neu.csye6220.studentcms.entity.Course;

@Service
@Transactional
public class CourseService {

    @Autowired
    private CourseDao courseDao;

    public List<Course> getAllCourses() {
        return courseDao.findAll();
    }

    public Course getCourseById(Long id) {
        return courseDao.findById(id);
    }
}
