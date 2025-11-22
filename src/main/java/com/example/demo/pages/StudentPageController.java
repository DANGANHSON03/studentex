package com.example.demo.pages;

import com.example.demo.dto.StudentRequest;
import com.example.demo.service.ClassService;
import com.example.demo.service.StudentService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/students")
@RequiredArgsConstructor
public class StudentPageController {
    private final StudentService studentService;
    private final ClassService classService;

    @GetMapping
    public String listPage(Model model) {
        model.addAttribute("students", studentService.getAll(null, null));
        return "student-list";
    }

    @GetMapping("/new")
    public String createPage(Model model) {
        model.addAttribute("student", new StudentRequest());
        model.addAttribute("classes", classService.getAll());
        return "student-form";
    }
}
