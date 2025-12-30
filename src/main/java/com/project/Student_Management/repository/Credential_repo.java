package com.project.Student_Management.repository;

import com.project.Student_Management.entity.Credential;
import com.project.Student_Management.entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface Credential_repo extends JpaRepository<Credential,Integer> {
    Credential findByStudent(Student student);
}
