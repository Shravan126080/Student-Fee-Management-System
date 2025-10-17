package com.DYP.DYP.services.impl;



import com.DYP.DYP.entity.StudentInfo;
import com.DYP.DYP.repository.StudentRepository;
import com.DYP.DYP.services.StudentInterface;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class StudentImpl implements StudentInterface {
    @Autowired
    public StudentRepository studentRepository;


    @Override
    public StudentInfo registerStudent(StudentInfo student) {
        if (student.getFee() == 0)
        {
            student.setFee(150000);
        }
        return studentRepository.save(student);
    }

    @Override
    public List<StudentInfo> getAllStudents() {
        return studentRepository.findAll();
    }

    @Override
    public List<StudentInfo> getPaidStudents() {

        return studentRepository.findByFeeStatus("Paid");
    }

    @Override
    public List<StudentInfo> getPendingStudents() {
        return studentRepository.findByFeeStatus("Pending");
    }


    @Override
    public Double getTotalPendingFees() {
        Double total = studentRepository.getTotalPendingFees();

        if (total != null) {
            System.out.println("Total Pending Fee from DB: ₹" + total);
            return total;
        } else {
            System.out.println("No pending fees found. Returning ₹0.0");
            return 0.0;
        }
    }

}





