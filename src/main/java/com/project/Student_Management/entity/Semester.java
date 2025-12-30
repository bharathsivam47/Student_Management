package com.project.Student_Management.entity;

import jakarta.persistence.*;

import java.math.BigDecimal;

@Entity
@Table(
        name = "semester_result"
        ,uniqueConstraints = {
                @UniqueConstraint(columnNames ={"student_id","sem_no"})
}
)
public class Semester {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    @Column(nullable = false)
    private Integer sem_no;
    @ManyToOne
    @JoinColumn(name = "student_id",nullable = false)
    private Student student;
    @Column(nullable = false, precision = 3, scale = 2)
    private BigDecimal Gpa;

    public Semester(BigDecimal gpa, Integer sem_no, Student student) {
        Gpa = gpa;
        this.sem_no = sem_no;
        this.student = student;
    }

    public BigDecimal getGpa() {
        return Gpa;
    }

    public void setGpa(BigDecimal gpa) {
        Gpa = gpa;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public Integer getSem_no() {
        return sem_no;
    }

    public void setSem_no(Integer sem_no) {
        this.sem_no = sem_no;
    }

    public Student getStudent() {
        return student;
    }

    public void setStudent(Student student) {
        this.student = student;
    }
}
