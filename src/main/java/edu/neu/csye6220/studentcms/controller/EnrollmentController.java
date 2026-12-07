package edu.neu.csye6220.studentcms.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import edu.neu.csye6220.studentcms.service.EnrollmentService;
import jakarta.servlet.http.HttpSession;

@Controller
public class EnrollmentController {

    @Autowired
    private EnrollmentService enrollmentService;

    @PostMapping("/enroll/{courseId}")
    public String enrollInCourse(@PathVariable Long courseId,
                                 HttpSession session,
                                 RedirectAttributes redirectAttributes) {

        Long studentId = (Long) session.getAttribute("studentId");
        if (studentId == null) {
            return "redirect:/login";
        }

        boolean success = enrollmentService.enrollStudent(studentId, courseId);
        if (success) {
            redirectAttributes.addFlashAttribute("message", "Enrollment successful.");
        } else {
            redirectAttributes.addFlashAttribute("message", "You are already enrolled in this course.");
        }

        return "redirect:/courses";
    }

    @GetMapping("/my-courses")
    public String showMyCourses(Model model, HttpSession session) {
        Long studentId = (Long) session.getAttribute("studentId");
        if (studentId == null) {
            return "redirect:/login";
        }

        model.addAttribute("enrollments", enrollmentService.getEnrollmentsByStudentId(studentId));
        return "enrollment/my-courses";
    }

    @PostMapping("/unenroll/{enrollmentId}")
    public String unenrollFromCourse(@PathVariable Long enrollmentId,
            HttpSession session,
            RedirectAttributes redirectAttributes) {

        Long studentId = (Long) session.getAttribute("studentId");
        if (studentId == null) {
            return "redirect:/login";
        }

        enrollmentService.unenrollStudent(enrollmentId);
        redirectAttributes.addFlashAttribute("message", "Successfully unenrolled.");
        return "redirect:/my-courses";
    }
}
