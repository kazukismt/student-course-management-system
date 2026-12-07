package edu.neu.csye6220.studentcms.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import edu.neu.csye6220.studentcms.service.CourseService;
import jakarta.servlet.http.HttpSession;

@Controller
public class CourseController {

    @Autowired
    private CourseService courseService;

    @GetMapping("/courses")
    public String browseCourses(Model model, HttpSession session) {
        if (session.getAttribute("studentId") == null) {
            return "redirect:/login";
        }

        model.addAttribute("courses", courseService.getAllCourses());
        return "course/browse";
    }
}
