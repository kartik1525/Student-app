package com.student.student.controller;

import java.util.List;

import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.beans.factory.annotation.Autowired;

import com.student.student.service.StudentService;
import com.student.student.model.StudentModel;

@RestController
@RequestMapping("/students")
public class StudentController {
    @Autowired
    private StudentService studentService;
    
    @GetMapping("/getall")
    public List<StudentModel> getAllStudents() {
        return studentService.getAllStudents();
    }

    @PostMapping
    public StudentModel addStudent(@RequestBody StudentModel student) {
        return studentService.addStudent(student);
    }

    @PutMapping
    public StudentModel updateStudent(@RequestBody StudentModel student) {
        return studentService.updateStudent(student);
    }

    @DeleteMapping("/{rollno}")
    public void deleteStudent(@PathVariable Long rollno) {
        studentService.deleteStudent(rollno);
    }

    @PostMapping("/bulk")
    public List<StudentModel> addStudentsBulk(@RequestBody List<StudentModel> students) {
        return studentService.addStudentsBulk(students);
    }

    @PutMapping("/bulk")
    public List<StudentModel> updateStudentsBulk(@RequestBody List<StudentModel> students) {
        return studentService.updateStudentsBulk(students);
    }

    @DeleteMapping("/bulk")
    public void deleteStudentsBulk(@RequestBody List<Long> rollnos) {
        studentService.deleteStudentsBulk(rollnos);
    }

}
