package edu.neu.csye6220.studentcms.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import edu.neu.csye6220.studentcms.entity.Student;
import edu.neu.csye6220.studentcms.service.StudentService;
import jakarta.servlet.http.HttpSession;

@Controller
public class AuthController {

    @Autowired
    private StudentService studentService;

    @GetMapping("/register")
    public String showRegisterPage() {
        return "auth/register";
    }

    @PostMapping("/register")
    public String register(@RequestParam String name,
                           @RequestParam String email,
                           @RequestParam String password,
                           RedirectAttributes redirectAttributes) {

        boolean success = studentService.registerStudent(name, email, password);
        if (!success) {
            redirectAttributes.addFlashAttribute("message", "This email is already registered.");
            return "redirect:/register";
        }

        redirectAttributes.addFlashAttribute("message", "Registration successful. Please log in.");
        return "redirect:/login";
    }

    @GetMapping("/login")
    public String showLoginPage() {
        return "auth/login";
    }

    @PostMapping("/login")
    public String login(@RequestParam String email,
                        @RequestParam String password,
                        HttpSession session,
                        RedirectAttributes redirectAttributes) {

        Student student = studentService.login(email, password);
        if (student == null) {
            redirectAttributes.addFlashAttribute("message", "Invalid email or password.");
            return "redirect:/login";
        }

        session.setAttribute("studentId", student.getId());
        session.setAttribute("studentName", student.getName());
        return "redirect:/courses";
    }

    @GetMapping("/logout")
    public String logout(HttpSession session) {
        session.invalidate();
        return "redirect:/login";
    }
}
