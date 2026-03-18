package laxman.studentapp.controller;

import laxman.studentapp.model.Student;
import laxman.studentapp.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class StudentController {

    @Autowired
    private StudentService studentService;

    // Home Page: Fetches list of all student records and displays the form [cite: 6, 51, 52]
    @GetMapping("/")
    public String viewHomePage(Model model) {
        model.addAttribute("listStudents", studentService.getAllStudents());
        model.addAttribute("newStudent", new Student());
        return "index"; // Returns the index.html template [cite: 45]
    }

    // Creates a new student record based on user input [cite: 49, 50]
    @PostMapping("/api/students")
    public String saveStudent(@ModelAttribute("newStudent") Student student, Model model) {
        try {
            studentService.saveStudent(student); // [cite: 57]
        } catch (Exception e) {
            // If duplicate email, reload page with error message
            model.addAttribute("error", e.getMessage());
            model.addAttribute("listStudents", studentService.getAllStudents());
            return "index";
        }
        // Page must refresh after successful submission [cite: 17]
        return "redirect:/"; 
    }
}
