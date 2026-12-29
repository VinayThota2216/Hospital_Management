package com.vinay.hospitalmanagement.mapper;

import com.vinay.hospitalmanagement.dto.AppointmentRequest;
import com.vinay.hospitalmanagement.dto.AppointmentResponse;
import com.vinay.hospitalmanagement.dto.PrescriptionRequest;
import com.vinay.hospitalmanagement.dto.PrescriptionResponse;
import com.vinay.hospitalmanagement.entity.Appointment;
import com.vinay.hospitalmanagement.entity.Doctor;
import com.vinay.hospitalmanagement.entity.Patient;
import com.vinay.hospitalmanagement.entity.Prescription;

public class PrescriptionMapper {
    public static Prescription prescriptionRequestToEntity(PrescriptionRequest prescriptionRequest, Doctor doctor, Patient patient) {

        Prescription prescription = new Prescription();

        prescription.setDoctor(doctor);
        prescription.setMedicineDetails(prescriptionRequest.getMedicineDetails());
        prescription.setPatient(patient);
        prescription.setPrescriptionDate(prescriptionRequest.getPrescriptionDate());

        return prescription;
    }

    public static PrescriptionResponse prescriptionEntityToResponse(Prescription prescription){

        PrescriptionResponse prescriptionResponse = new PrescriptionResponse();

        prescriptionResponse.setPrescriptionId(prescription.getPrescriptionId());
        prescriptionResponse.setDoctorId(prescription.getDoctor().getDoctorId());
        prescriptionResponse.setPrescriptionDate(prescription.getPrescriptionDate());
        prescriptionResponse.setPatientId(prescription.getPatient().getPatientId());
        prescriptionResponse.setMedicineDetails(prescription.getMedicineDetails());

        return prescriptionResponse;
    }
}
