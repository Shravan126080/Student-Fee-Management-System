package com.DYP.DYP.entity;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
@Table
public class StudentInfo {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private String email;
    private String course;
    private String contact;

    private double fee = 150000; // default
    private String feeStatus;  // NEW COLUMN added

    @PrePersist
    @PreUpdate
    public void updateFeeStatus() {
        this.feeStatus = (fee >= 150000) ? "Paid" : "Pending";
    }



}


