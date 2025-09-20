package com.student.student.service;

import java.util.List;
import org.springframework.stereotype.Service;
import org.springframework.beans.factory.annotation.Autowired;  

import com.student.student.repository.StudentRepository;
import com.student.student.model.StudentModel;


@Service
public class StudentService {
    @Autowired
    private StudentRepository studentRepository;

    public List<StudentModel> getAllStudents() {
        return studentRepository.findAll();
    }

    public StudentModel addStudent(StudentModel student) {
        return studentRepository.save(student);
    }

    public StudentModel updateStudent(StudentModel student) {
        return studentRepository.save(student);
    }

    public void deleteStudent(Long rollno) {
        studentRepository.deleteById(rollno);
    }

    public List<StudentModel> addStudentsBulk(List<StudentModel> students) {
        return studentRepository.saveAll(students);
    }

    public List<StudentModel> updateStudentsBulk(List<StudentModel> students) {
        return studentRepository.saveAll(students);
    }

    public void deleteStudentsBulk(List<Long> rollnos) {
        for (Long rollno : rollnos) {
            studentRepository.deleteById(rollno);
        }
    }
}
