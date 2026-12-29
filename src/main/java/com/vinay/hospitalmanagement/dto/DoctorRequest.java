package com.vinay.hospitalmanagement.dto;

import lombok.Data;

@Data
public class DoctorRequest {

    private Long departmentId;
    private String doctorName;
    private String email;
    private String mobileNumber;
    private String specialization;
}
