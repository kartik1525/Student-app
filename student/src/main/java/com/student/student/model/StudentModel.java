package com.student.student.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity
public class StudentModel {
    @Id
    private Long rollno;
    private String name;
    private String branch;
    private double cgpa;

    public StudentModel(Long rollno, String name, String branch, double cgpa) {
        this.rollno = rollno;
        this.name = name;
        this.branch = branch;
        this.cgpa = cgpa;
    }

    public StudentModel() {
        this.rollno = 0L;
        this.name = "";
        this.branch = "";
        this.cgpa = 0.0;
    }
    public Long getRollno() {
        return rollno;
    }
    public void setRollno(Long rollno) {
        this.rollno = rollno;
    }
    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }
    public String getBranch() {
        return branch;
    }
    public void setBranch(String branch) {
        this.branch = branch;
    }
    public double getCgpa() {
        return cgpa;
    }
    public void setCgpa(double cgpa) {
        this.cgpa = cgpa;
    }
}