package com.example.demo.pages;

import com.example.demo.dto.ClassResponse;
import com.example.demo.service.ClassService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequiredArgsConstructor
@RequestMapping("/classes")
public class ClassPageController {
    private final ClassService classService;

    @GetMapping
    public String listPage(Model model) {
        model.addAttribute("classes", classService.getAll());
        return "class-list";
    }

    @GetMapping("/new")
    public String createPage(Model model) {
        model.addAttribute("classForm", new ClassResponse());
        return "class-form";
    }
}

