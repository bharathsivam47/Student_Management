package com.project.Student_Management.entity;

import com.project.Student_Management.enum_pack.CollegeRole;
import com.project.Student_Management.enum_pack.Dept;
import jakarta.persistence.*;


@Entity
public class Staff {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    @Column(nullable = false)
    private String name;
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private CollegeRole role;
    @Column(nullable = false)
    @Enumerated(EnumType.STRING)
    private Dept dept;
    @Column(unique = true,nullable = false)
    private String mail;
    public Staff() {
    }

    public Staff(CollegeRole role, String name,Dept dept,String mail) {
        this.role = role;
        this.name = name;
        this.dept=dept;
        this.mail=mail;
    }

    public String getMail() {
        return mail;
    }

    public void setMail(String mail) {
        this.mail = mail;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public CollegeRole getRole() {
        return role;
    }

    public void setRole(CollegeRole role) {
        this.role = role;
    }

    public Dept getDept() {
        return dept;
    }

    public void setDept(Dept dept) {
        this.dept = dept;
    }
}
