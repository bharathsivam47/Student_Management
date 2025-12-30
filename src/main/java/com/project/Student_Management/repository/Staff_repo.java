package com.project.Student_Management.repository;

import com.project.Student_Management.entity.Staff;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface Staff_repo extends JpaRepository<Staff,Integer> {
    Staff findByMail(String mail);
 //   Staff findByRole(String role);
    List<Staff> findByDept(String dept);
}
