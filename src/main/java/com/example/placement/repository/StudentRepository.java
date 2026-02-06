package com.example.placement.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.placement.entity.Student;

public interface StudentRepository extends JpaRepository<Student, Long> {
}
