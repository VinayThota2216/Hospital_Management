package com.vinay.hospitalmanagement.mapper;

import com.vinay.hospitalmanagement.dto.AppointmentRequest;
import com.vinay.hospitalmanagement.dto.AppointmentResponse;
import com.vinay.hospitalmanagement.entity.Appointment;
import com.vinay.hospitalmanagement.entity.Doctor;
import com.vinay.hospitalmanagement.entity.Patient;

public class AppointmentMapper {

    public static Appointment appointmentRequestToEntity(AppointmentRequest appointmentRequest, Patient patient, Doctor doctor) {
        Appointment appointment = new Appointment();

        appointment.setAppointmentDate(appointmentRequest.getAppointmentDate());
        appointment.setDoctor(doctor);
        appointment.setPatient(patient);
        appointment.setReason(appointmentRequest.getReason());
        appointment.setStatus(appointmentRequest.getStatus());

        return appointment;
    }

    public static AppointmentResponse appointmentEntityToResponse(Appointment appointment){

        AppointmentResponse appointmentResponse = new AppointmentResponse();

        appointmentResponse.setAppointmentId(appointment.getAppointmentId());
        appointmentResponse.setAppointmentDate(appointment.getAppointmentDate());
        appointmentResponse.setDoctorId(appointment.getDoctor().getDoctorId());
        appointmentResponse.setPatientId(appointment.getPatient().getPatientId());
        appointmentResponse.setReason(appointment.getReason());
        appointmentResponse.setStatus(appointment.getStatus());

        return appointmentResponse;
    }
}
