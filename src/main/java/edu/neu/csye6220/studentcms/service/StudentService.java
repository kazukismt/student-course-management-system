package edu.neu.csye6220.studentcms.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import edu.neu.csye6220.studentcms.dao.StudentDao;
import edu.neu.csye6220.studentcms.entity.Student;

@Service
@Transactional
public class StudentService {

    @Autowired
    private StudentDao studentDao;

    public boolean registerStudent(String name, String email, String password) {
        if (studentDao.findByEmail(email) != null) {
            return false;
        }

        Student student = new Student(name, email, password);
        studentDao.save(student);
        return true;
    }

    public Student login(String email, String password) {
        Student student = studentDao.findByEmail(email);
        if (student == null) {
            return null;
        }

        if (!student.getPassword().equals(password)) {
            return null;
        }

        return student;
    }
}
