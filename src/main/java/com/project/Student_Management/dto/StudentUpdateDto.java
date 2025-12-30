package com.project.Student_Management.dto;

import com.project.Student_Management.enum_pack.Dept;

import java.time.LocalDate;

public class StudentUpdateDto {
    private Integer id;
    private String Regno;
    private String firstname;
    private String lastname;
    private String mail;
    private Dept dept;
    private LocalDate dob;
    private Character gender;

    public StudentUpdateDto() {
    }

    public StudentUpdateDto(Dept dept, LocalDate dob, String firstname, Character gender, String lastname, String mail, String regno) {
        this.dept = dept;
        this.dob = dob;
        this.firstname = firstname;
        this.gender = gender;
        this.lastname = lastname;
        this.mail = mail;
        Regno = regno;
    }

    public Integer getId() {
        return id;
    }




    public String getDept() {
        return dept+"";
    }

    public void setDept(Dept dept) {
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
        return Regno;
    }

    public void setRegno(String regno) {
        Regno = regno;
    }
}
