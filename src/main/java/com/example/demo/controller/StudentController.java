package com.example.demo.controller;

import com.example.demo.dto.StudentRequest;
import com.example.demo.dto.StudentResponse;
import com.example.demo.service.StudentService;
import lombok.RequiredArgsConstructor;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/students")
@RequiredArgsConstructor
public class StudentController {

    private final StudentService studentService;

    @GetMapping
    public String listPage(Model model) {
        model.addAttribute("students", studentService.getAll(null, null));
        return "student-list";
    }
    @GetMapping("/all")
    public List<StudentResponse> getAll(
            @RequestParam(required = false) String name,
            @RequestParam(required = false) String code
    ) {
        return studentService.getAll(name, code);
    }
    @GetMapping("/{id}")
    public StudentResponse getById(@PathVariable Long id) {
        return studentService.getById(id);
    }


    @PostMapping
    public StudentResponse create(@RequestBody StudentRequest req) {
        return studentService.create(req);
    }

    @PutMapping("/{id}")
    public StudentResponse update(
            @PathVariable Long id,
            @RequestBody StudentRequest req
    ) {
        return studentService.update(id, req);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        studentService.delete(id);
    }

    @PostMapping("/change-status")
    public void changeStatus(
            @RequestParam List<Long> ids,
            @RequestParam String status
    ) {
        studentService.changeStatus(ids, status);
    }
}

