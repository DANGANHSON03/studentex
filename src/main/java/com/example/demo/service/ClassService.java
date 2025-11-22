package com.example.demo.service;

import com.example.demo.dto.ClassResponse;
import com.example.demo.entity.ClassRoom;
import com.example.demo.repository.ClassRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ClassService {

    private final ClassRepository classRepo;

    // CREATE
    public ClassResponse create(String name) {

        if (classRepo.existsByName(name)) {
            throw new RuntimeException("Tên lớp đã tồn tại!");
        }

        ClassRoom c = new ClassRoom();
        c.setName(name);
        classRepo.save(c);

        return toResp(c);
    }

    // GET ALL
    public List<ClassResponse> getAll() {
        return classRepo.findAll()
                .stream()
                .map(this::toResp)
                .toList();
    }

    // GET BY ID
    public ClassResponse getById(Long id) {
        ClassRoom c = classRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Không tìm thấy lớp!"));
        return toResp(c);
    }

    // UPDATE
    public ClassResponse update(Long id, String name) {

        ClassRoom c = classRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Không tìm thấy lớp!"));

        // check trùng tên nhưng cho phép giữ nguyên
        if (!c.getName().equals(name) && classRepo.existsByName(name)) {
            throw new RuntimeException("Tên lớp đã tồn tại!");
        }

        c.setName(name);
        classRepo.save(c);

        return toResp(c);
    }

    // DELETE
    public void delete(Long id) {
        if (!classRepo.existsById(id)) {
            throw new RuntimeException("Lớp không tồn tại!");
        }
        classRepo.deleteById(id);
    }


    // MAPPER
    private ClassResponse toResp(ClassRoom c) {
        ClassResponse r = new ClassResponse();
        r.setId(c.getId());
        r.setName(c.getName());
        return r;
    }
}
