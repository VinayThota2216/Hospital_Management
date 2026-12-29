package com.vinay.hospitalmanagement.mapper;

import com.vinay.hospitalmanagement.dto.AppointmentRequest;
import com.vinay.hospitalmanagement.dto.AppointmentResponse;
import com.vinay.hospitalmanagement.dto.DoctorRequest;
import com.vinay.hospitalmanagement.dto.DoctorResponse;
import com.vinay.hospitalmanagement.entity.Appointment;
import com.vinay.hospitalmanagement.entity.Department;
import com.vinay.hospitalmanagement.entity.Doctor;

public class DoctorMapper {

    public static Doctor doctorRequestToEntity(DoctorRequest doctorRequest, Department department) {

        Doctor doctor = new Doctor();

        doctor.setDoctorName(doctorRequest.getDoctorName());
        doctor.setDepartment(department);
        doctor.setEmail(doctorRequest.getEmail());
        doctor.setMobileNumber(doctorRequest.getMobileNumber());
        doctor.setSpecialization(doctorRequest.getSpecialization());

        return doctor;
    }

    public static DoctorResponse doctorEntityToResponse(Doctor doctor){

        DoctorResponse doctorResponse = new DoctorResponse();

        doctorResponse.setDoctorId(doctor.getDoctorId());
        doctorResponse.setDepartmentId(doctor.getDepartment().getDepartmentId());
        doctorResponse.setDoctorName(doctor.getDoctorName());
        doctorResponse.setEmail(doctor.getEmail());
        doctorResponse.setMobileNumber(doctor.getMobileNumber());
        doctorResponse.setSpecialization(doctor.getSpecialization());

        return doctorResponse;
    }
}
