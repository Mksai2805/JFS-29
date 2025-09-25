package com.cg.studentManagemenetSystem29.repo;

import org.springframework.data.jpa.repository.JpaRepository;

import com.cg.studentManagemenetSystem29.entity.Student;

public interface StudentRepositry extends JpaRepository<Student, Long> {

}
