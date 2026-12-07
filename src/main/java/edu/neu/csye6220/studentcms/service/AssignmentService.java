package edu.neu.csye6220.studentcms.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import edu.neu.csye6220.studentcms.dao.AssignmentDao;
import edu.neu.csye6220.studentcms.entity.Assignment;

@Service
@Transactional
public class AssignmentService {

    @Autowired
    private AssignmentDao assignmentDao;

    public List<Assignment> getAssignmentsByCourseId(Long courseId) {
        return assignmentDao.findByCourseId(courseId);
    }
}
