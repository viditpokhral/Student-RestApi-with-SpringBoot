package com.example.learning.controller;

import java.util.Collections;
import java.util.List;
import java.util.Map;

import com.example.learning.dto.AddStudentsRequestsDto;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.example.learning.dto.StudentDto;
import com.example.learning.service.StudentService;

import lombok.RequiredArgsConstructor;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/students")
public class StudentController{

    private final StudentService studentService;

    @GetMapping
    public ResponseEntity<List<StudentDto>> getAllStudent(){
        return ResponseEntity.ok(studentService.getAllStudents());
    }
    @GetMapping("/{id}")
    public ResponseEntity<List<StudentDto>> getStudentById(@PathVariable Long id){
        return ResponseEntity.ok(Collections.singletonList(studentService.getStudentsBYId(id)));
    }

    @PostMapping
    public ResponseEntity<StudentDto> addStudent(@RequestBody @Valid AddStudentsRequestsDto addStudentsRequestsDto){
        return ResponseEntity.status(HttpStatus.CREATED).body(studentService.createNewStudent(addStudentsRequestsDto));
    }

     @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteStudent(@PathVariable Long id){
        studentService.deleteStudentById(id);
        return ResponseEntity.noContent().build();
    }

    @PutMapping("/{id}")
    public ResponseEntity<StudentDto> updateStudent(@PathVariable Long id,
                                                    @RequestBody @Valid AddStudentsRequestsDto addStudentRequestDto){
        return  ResponseEntity.ok(studentService.updateStudent(id, addStudentRequestDto));
    }

    @PatchMapping("/{id}")
    public  ResponseEntity<StudentDto> updatePartialStudent(@PathVariable Long id,
                                                            @RequestBody Map<String, Object> updates){
        return ResponseEntity.ok(studentService.updatePartialStudent(id, updates));
    }
}