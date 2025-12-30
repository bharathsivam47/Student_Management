package com.project.Student_Management.service;

import com.project.Student_Management.dto.StaffDto;
import com.project.Student_Management.dto.StudentDto;
import com.project.Student_Management.dto.StudentUpdateDto;
import com.project.Student_Management.entity.Student;

import java.math.BigDecimal;
import java.util.List;

public interface Serviceint {
    //Students
    StudentDto addStudent(StudentDto studentDto);
    List<StudentDto> getAllStudents();
    StudentDto getStudent(String regno);
    List<StudentDto> getAllStudents(String dept);
    StudentDto updateDetail(StudentUpdateDto studentDto);
    Boolean deleteStudent(String regno);
    //Staff
    StaffDto addStaff(StaffDto staffDto);
    StaffDto update(StaffDto staffDto);
    List<StaffDto> getAllstaff();
    List<StaffDto> getStaffBydept(String dept);
    StaffDto getStaff(String mail);

}
