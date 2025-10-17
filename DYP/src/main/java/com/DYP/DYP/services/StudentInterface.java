package com.DYP.DYP.services;

import com.DYP.DYP.entity.StudentInfo;

import java.util.List;

public interface StudentInterface {
    StudentInfo registerStudent(StudentInfo student);
    List<StudentInfo> getAllStudents();
    List<StudentInfo> getPaidStudents();
    List<StudentInfo> getPendingStudents();
    Double getTotalPendingFees();




}
