package com.project.Student_Management.controller;

import com.project.Student_Management.dto.StudentDto;
import com.project.Student_Management.service.Serviceint;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;



@RestController
@RequestMapping("/api")
public class StudentController {
    private final Serviceint serviceint;

    public StudentController(Serviceint serviceint) {
        this.serviceint = serviceint;
    }
    @PostMapping("/AddStudent")
    public ResponseEntity<StudentDto> addStudent(@RequestBody StudentDto studentDto)
    {
        StudentDto studentDto1=serviceint.addStudent(studentDto);

        return ResponseEntity.status(HttpStatus.CREATED).body(studentDto1);
    }

}
