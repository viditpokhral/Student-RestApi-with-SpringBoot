package com.example.learning.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.learning.entity.Student;

@Repository
public interface StudentRepository extends JpaRepository<Student, Long>{

    Long id(Long id);
}