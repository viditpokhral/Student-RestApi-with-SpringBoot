package com.example.learning.service;

import java.util.List;
import java.util.Map;

import com.example.learning.dto.AddStudentsRequestsDto;
import com.example.learning.dto.StudentDto;
import org.jspecify.annotations.Nullable;

public interface StudentService{
    List<StudentDto> getAllStudents();

    StudentDto getStudentsBYId(Long id);

    StudentDto createNewStudent(AddStudentsRequestsDto addStudentsRequestsDto);

    void deleteStudentById(Long id);

    StudentDto updateStudent(Long id, AddStudentsRequestsDto addStudentRequestDto);

    StudentDto updatePartialStudent(Long id, Map<String, Object> updates);
}