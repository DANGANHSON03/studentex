package com.example.demo.controller;

import com.example.demo.dto.ClassResponse;
import com.example.demo.service.ClassService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/classes")
@RequiredArgsConstructor
public class ClassController {

    private final ClassService classService;

    @GetMapping
    public List<ClassResponse> getAll() {
        return classService.getAll();
    }

    @GetMapping("/{id}")
    public ClassResponse getById(@PathVariable Long id) {
        return classService.getById(id);
    }

    @PostMapping
    public ClassResponse create(@RequestBody ClassResponse req) {
        return classService.create(req.getName());
    }

    @PutMapping("/{id}")
    public ClassResponse update(
            @PathVariable Long id,
            @RequestBody ClassResponse req
    ) {
        return classService.update(id, req.getName());
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        classService.delete(id);
    }
}
