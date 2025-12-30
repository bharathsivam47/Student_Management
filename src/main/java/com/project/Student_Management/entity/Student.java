package com.project.Student_Management.entity;

import jakarta.persistence.*;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Entity
public class Student {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    @Column(nullable = false,unique = true)
    private String regno;
    @Column(nullable = false)
    private String firstname;
    private String lastname;
    @Column(nullable = false)
    private String dept;
    @Column(nullable = false)
    private Character gender;
    @Column(nullable = false,unique = true)
    private String mail;
    @Column(nullable = false)
    private LocalDate dob;
    @OneToMany(mappedBy = "student",cascade = CascadeType.ALL,orphanRemoval = true)
    private List<Semester> semesterList=new ArrayList<>();

    public Student(String dept, List<Semester> semesterList, String regno, String mail, String lastname, Character gender, String firstname, LocalDate dob) {
        this.dept = dept;
        this.semesterList = semesterList;
        this.regno = regno;
        this.mail = mail;
        this.lastname = lastname;
        this.gender = gender;
        this.firstname = firstname;
        this.dob = dob;
    }

    public Student() {
    }

    public Integer getId() {
        return id;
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

    public String getMail() {
        return mail;
    }

    public void setMail(String mail) {
        this.mail = mail;
    }

    public String getRegno() {
        return regno;
    }

    public void setRegno(String regno) {
        this.regno = regno;
    }

    public List<Semester> getSemesterList() {
        return semesterList;
    }

    public void setSemesterList(List<Semester> semesterList) {
        this.semesterList = semesterList;
    }
}
