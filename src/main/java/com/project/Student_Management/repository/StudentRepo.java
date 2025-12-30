package com.project.Student_Management.repository;

import com.project.Student_Management.entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface StudentRepo extends JpaRepository<Student,Integer> {
     Student findByMail(String mail);
     Student findByRegno(String regno);
     List<Student> findAllByDept(String dept);
}
