package com.example.studentms.controller;

import org.springframework.ui.Model;import com.example.studentms.service.StudentService;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class StudentController {
    private final StudentService studentService;

    public StudentController(StudentService studentService) {
        this.studentService = studentService;
    }

    @GetMapping("/students")
    public String students(Model model) {
        model.addAttribute("students",studentService.getAllStudents());
        return "students";
    }

}
