package com.DYP.DYP.controller;


import com.DYP.DYP.entity.StudentInfo;
import com.DYP.DYP.services.StudentInterface;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class StudentController {
    @Autowired
    public StudentInterface studentInterface;

    @PostMapping("/register")                        //Registrations
    public StudentInfo registerStudent(@RequestBody StudentInfo student) {
        return studentInterface.registerStudent(student);
    }

    @GetMapping("/all")                          //Showing all Data
    public List<StudentInfo> getAllStudents() {

        return studentInterface.getAllStudents();
    }

    @GetMapping("/paid")                 //    fetching all data for paid Students
    public List<StudentInfo> getPaidStudents() {

        return studentInterface.getPaidStudents();
    }
    @GetMapping("/Pending")    //   fetching all data for Pending Students
    public  List<StudentInfo>GetPendingStudents(){

        return studentInterface.getPendingStudents();
    }
    @GetMapping("/pending-fee/total")
    public Double getTotalPendingFee() {
        return studentInterface.getTotalPendingFees();
    }

}



