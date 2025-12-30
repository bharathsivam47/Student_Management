package com.project.Student_Management.dto;

import jakarta.persistence.Column;

import java.math.BigDecimal;
import java.time.LocalDate;

public class StudentDto {
    private Integer id;
    private String regno;
    private String firstname;
    private String lastname;
    private String dept;
    private Character gender;
    private String mail;
    private LocalDate dob;
    private BigDecimal cgpa;
    public StudentDto() {
    }

    public StudentDto(BigDecimal cgpa, String dept, LocalDate dob, String firstname, Character gender, Integer id, String lastname, String regno, String mail) {
        this.cgpa = cgpa;
        this.dept = dept;
        this.dob = dob;
        this.firstname = firstname;
        this.gender = gender;
        this.id = id;
        this.lastname = lastname;
        this.regno = regno;
        this.mail = mail;
    }

    public StudentDto(Integer id, String dept, LocalDate dob, String firstname, Character gender, String lastname,
                      String mail, String regno) {
        this.dept = dept;
        this.dob = dob;
        this.firstname = firstname;
        this.gender = gender;
        this.lastname = lastname;
        this.mail = mail;
        this.regno = regno;
        this.id=id;
    }


    public BigDecimal getCgpa() {
        return cgpa;
    }

    public void setCgpa(BigDecimal cgpa) {
        this.cgpa = cgpa;
    }

    public Integer getId()
    {
        return id;
    }
    public void setId(Integer id)
    {
        this.id=id;
    }

    public String getDept() {
        return dept;
    }

    public void setDept(String dept) {
        this.dept = dept;
    }

    public LocalDate getDob() {
        return dob;
    }

    public void setDob(LocalDate dob) {
        this.dob = dob;
    }

    public String getFirstname() {
        return firstname;
    }

    public void setFirstname(String firstname) {
        this.firstname = firstname;
    }

    public Character getGender() {
        return gender;
    }

    public void setGender(Character gender) {
        this.gender = gender;
    }

    public String getLastname() {
        return lastname;
    }

    public void setLastname(String lastname) {
        this.lastname = lastname;
    }

    public String getRegno() {
        return regno;
    }

    public void setRegno(String regno) {
        this.regno = regno;
    }

    public String getMail() {
        return mail;
    }

    public void setMail(String mail) {
        this.mail = mail;
    }
}
