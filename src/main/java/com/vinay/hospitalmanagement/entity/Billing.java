package com.vinay.hospitalmanagement.entity;

import jakarta.persistence.*;
import lombok.Data;

import java.util.Date;
import java.util.List;

@Entity
@Data
@Table(name = "billing")
public class Billing {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long billId;


    private double totalAmount;
    private String billStatus;
    private Date billDate;

    @JoinColumn(name = "patient_id")
    @ManyToOne
    private Patient patient;

    @OneToMany(mappedBy = "billing")
    private List<Payment> payments;
}
