package com.vinay.hospitalmanagement.dto;

import lombok.Data;

@Data
public class DoctorResponse {
    private Long doctorId;
    private Long departmentId;
    private String doctorName;
    private String email;
    private String mobileNumber;
    private String specialization;
}
