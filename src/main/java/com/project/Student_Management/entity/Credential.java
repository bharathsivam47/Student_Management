package com.project.Student_Management.entity;

import com.project.Student_Management.enum_pack.CollegeRole;

import jakarta.persistence.*;

import java.time.LocalDate;

@Entity
public class Credential {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    @Column(nullable = false)
    private String Username;
    @Column(nullable = false)
    private String password;
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private CollegeRole role;
    @Column(nullable = false)
    private LocalDate createdAT;
    @Column(nullable = false)
    private boolean enable;

    public Credential(LocalDate createdAT, boolean enable, String password, CollegeRole role, String username) {
        this.createdAT = createdAT;
        this.enable = enable;
        this.password = password;
        this.role = role;
        Username = username;
    }

    public LocalDate getCreatedAT() {
        return createdAT;
    }

    public void setCreatedAT(LocalDate createdAT) {
        this.createdAT = createdAT;
    }

    public boolean isEnable() {
        return enable;
    }

    public void setEnable(boolean enable) {
        this.enable = enable;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public CollegeRole getRole() {
        return role;
    }

    public void setRole(CollegeRole role) {
        this.role = role;
    }

    public String getUsername() {
        return Username;
    }

    public void setUsername(String username) {
        Username = username;
    }
}
