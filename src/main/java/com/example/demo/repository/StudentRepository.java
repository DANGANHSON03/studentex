package com.example.demo.repository;

import com.example.demo.entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface StudentRepository extends JpaRepository<Student, Long> {

    boolean existsByCode(String code);

    @Query("""
        SELECT s FROM Student s 
        WHERE (:name IS NULL OR s.name LIKE %:name%)
        AND (:code IS NULL OR s.code LIKE %:code%)
    """)
    List<Student> search(
            @Param("name") String name,
            @Param("code") String code
    );
}
