package edu.neu.csye6220.studentcms.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import edu.neu.csye6220.studentcms.service.AssignmentService;
import edu.neu.csye6220.studentcms.service.CourseService;
import jakarta.servlet.http.HttpSession;

@Controller
public class AssignmentController {

    @Autowired
    private AssignmentService assignmentService;

    @Autowired
    private CourseService courseService;

    @GetMapping("/courses/{courseId}/assignments")
    public String showAssignments(@PathVariable Long courseId, Model model, HttpSession session) {
        if (session.getAttribute("studentId") == null) {
            return "redirect:/login";
        }

        model.addAttribute("course", courseService.getCourseById(courseId));
        model.addAttribute("assignments", assignmentService.getAssignmentsByCourseId(courseId));
        return "assignment/list";
    }
}
