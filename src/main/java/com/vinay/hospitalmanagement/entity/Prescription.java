package com.vinay.hospitalmanagement.entity;

import jakarta.persistence.*;
import lombok.Data;

import java.util.Date;

@Entity
@Data
@Table(name = "prescription")
public class Prescription {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long prescriptionId;


    private String medicineDetails;
    private Date prescriptionDate;

    @JoinColumn(name = "patient_id")
    @ManyToOne
    Patient patient;


    @ManyToOne
    @JoinColumn(name = "doctor_id")
    private Doctor doctor;
}
