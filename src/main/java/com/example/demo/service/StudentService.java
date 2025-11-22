package com.example.demo.service;

import com.example.demo.dto.StudentRequest;
import com.example.demo.dto.StudentResponse;
import com.example.demo.entity.ClassRoom;
import com.example.demo.entity.Student;
import com.example.demo.repository.ClassRepository;
import com.example.demo.repository.StudentRepository;
import lombok.RequiredArgsConstructor;
import org.hibernate.engine.spi.Status;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
@RequiredArgsConstructor
public class StudentService {

    private final StudentRepository repo;
    private final ClassRepository classRepo;

    // CREATE
    public StudentResponse create(StudentRequest req) {

        if (repo.existsByCode(req.getCode())) {
            throw new RuntimeException("Mã sinh viên đã tồn tại!");
        }

        ClassRoom clazz = classRepo.findById(req.getClassId())
                .orElseThrow(() -> new RuntimeException("Không tìm thấy lớp!"));

        Student s = new Student();
        s.setName(req.getName());
        s.setCode(req.getCode());
        s.setEmail(req.getEmail());
        s.setStatus(Status.valueOf(req.getStatus()));
        s.setClazz(clazz);

        repo.save(s);
        return toResp(s);
    }

    // GET ALL + FILTER
    public List<StudentResponse> getAll(String name, String code) {
        return repo.search(name, code)
                .stream()
                .map(this::toResp)
                .toList();
    }

    // GET BY ID  ⬅⬅⬅  (bạn yêu cầu)
    public StudentResponse getById(Long id) {
        Student s = repo.findById(id)
                .orElseThrow(() -> new RuntimeException("Sinh viên không tồn tại!"));
        return toResp(s);
    }

    // UPDATE
    public StudentResponse update(Long id, StudentRequest req) {
        Student s = repo.findById(id)
                .orElseThrow(() -> new RuntimeException("Không tìm thấy sinh viên!"));

        // Nếu đổi code thì phải check unique
        if (!s.getCode().equals(req.getCode()) && repo.existsByCode(req.getCode())) {
            throw new RuntimeException("Mã sinh viên đã tồn tại!");
        }

        ClassRoom clazz = classRepo.findById(req.getClassId())
                .orElseThrow(() -> new RuntimeException("Không tìm thấy lớp!"));

        s.setName(req.getName());
        s.setCode(req.getCode());
        s.setEmail(req.getEmail());
        s.setStatus(Status.valueOf(req.getStatus()));
        s.setClazz(clazz);

        repo.save(s);
        return toResp(s);
    }

    // DELETE
    public void delete(Long id) {
        if (!repo.existsById(id)) {
            throw new RuntimeException("Sinh viên không tồn tại!");
        }
        repo.deleteById(id);
    }

    // CHANGE STATUS MULTIPLE
    public void changeStatus(List<Long> ids, String status) {
        Status st = Status.valueOf(status);

        List<Student> list = repo.findAllById(ids);
        list.forEach(s -> s.setStatus(st));

        repo.saveAll(list);
    }


    // MAPPER
    private StudentResponse toResp(Student s) {
        StudentResponse r = new StudentResponse();
        r.setId(s.getId());
        r.setName(s.getName());
        r.setCode(s.getCode());
        r.setEmail(s.getEmail());
        r.setStatus(s.getStatus().name());
        r.setClassName(s.getClazz().getName());
        return r;
    }
}
