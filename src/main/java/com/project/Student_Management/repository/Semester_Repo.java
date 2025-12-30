package com.project.Student_Management.repository;

import com.project.Student_Management.entity.Semester;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface Semester_Repo extends JpaRepository<Semester,Integer> {
}
