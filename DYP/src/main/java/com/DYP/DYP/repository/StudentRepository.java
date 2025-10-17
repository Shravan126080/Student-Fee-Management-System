package com.DYP.DYP.repository;

import com.DYP.DYP.entity.StudentInfo;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

public interface StudentRepository extends JpaRepository<StudentInfo, Long> {
    List<StudentInfo> findAll();
    List<StudentInfo>findByFeeStatus(String feeStatus);
    @Query("SELECT SUM(s.fee) FROM StudentInfo s WHERE s.feeStatus = 'Pending'")
    Double getTotalPendingFees();
}