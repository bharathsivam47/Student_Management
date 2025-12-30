package com.project.Student_Management.dto;

import com.project.Student_Management.enum_pack.CollegeRole;
import com.project.Student_Management.enum_pack.Dept;
;

public class StaffDto {
    private Integer id;
    private String name;
    private Dept dept;
    private CollegeRole role;
    private String mail;
    public StaffDto(Dept dept, String name,CollegeRole role,Integer id,String mail) {
        this.dept = dept;
        this.name = name;
        this.role=role;
        this.id=id;
        this.mail=mail;
    }

    public String getMail() {
        return mail;
    }

    public void setMail(String mail) {
        this.mail = mail;
    }

    public CollegeRole getRole() {
        return role;
    }

    public void setRole(CollegeRole role) {
        this.role = role;
    }

    public StaffDto() {
    }

    public Dept getDept() {
        return dept;
    }

    public void setDept(Dept dept) {
        this.dept = dept;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }


    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }
}
