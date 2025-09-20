package com.student.student.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.student.student.model.StudentModel;

public interface StudentRepository extends JpaRepository<StudentModel, Long> {

}
