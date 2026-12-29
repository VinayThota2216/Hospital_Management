package com.vinay.hospitalmanagement.mapper;

import com.vinay.hospitalmanagement.dto.AppointmentRequest;
import com.vinay.hospitalmanagement.dto.AppointmentResponse;
import com.vinay.hospitalmanagement.dto.MedicalRecordRequest;
import com.vinay.hospitalmanagement.dto.MedicalRecordResponse;
import com.vinay.hospitalmanagement.entity.Appointment;
import com.vinay.hospitalmanagement.entity.Doctor;
import com.vinay.hospitalmanagement.entity.MedicalRecord;
import com.vinay.hospitalmanagement.entity.Patient;

public class MedicalRecordMapper {

    public static MedicalRecord medicalRecordRequestToEntity(MedicalRecordRequest medicalRecordRequest, Doctor doctor, Patient patient){

        MedicalRecord medicalRecord = new MedicalRecord();

        medicalRecord.setDoctor(doctor);
        medicalRecord.setPatient(patient);
        medicalRecord.setDiagnosis( medicalRecordRequest.getDiagnosis());
        medicalRecord.setRecordDate(medicalRecordRequest.getRecordDate());
        medicalRecord.setTreatment(medicalRecordRequest.getTreatment());

        return medicalRecord;

    }

    public static MedicalRecordResponse medicalRecordEntityToResponse(MedicalRecord medicalRecord){

        MedicalRecordResponse medicalRecordResponse = new MedicalRecordResponse();

        medicalRecordResponse.setRecordId(medicalRecord.getRecordId());
        medicalRecordResponse.setDoctorId(medicalRecord.getDoctor().getDoctorId());
        medicalRecordResponse.setPatientId(medicalRecord.getPatient().getPatientId());
        medicalRecordResponse.setDiagnosis(medicalRecord.getDiagnosis());
        medicalRecordResponse.setRecordDate(medicalRecord.getRecordDate());
        medicalRecordResponse.setTreatment(medicalRecord.getTreatment());

        return medicalRecordResponse;
    }
}
