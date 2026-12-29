package com.vinay.hospitalmanagement.service;

import com.vinay.hospitalmanagement.dto.MedicalRecordRequest;
import com.vinay.hospitalmanagement.dto.MedicalRecordResponse;
import com.vinay.hospitalmanagement.entity.Doctor;
import com.vinay.hospitalmanagement.entity.MedicalRecord;
import com.vinay.hospitalmanagement.entity.Patient;
import com.vinay.hospitalmanagement.exception.DoctorNotFoundException;
import com.vinay.hospitalmanagement.exception.MedicalRecordNotFoundException;
import com.vinay.hospitalmanagement.exception.PatientNotFoundException;
import com.vinay.hospitalmanagement.mapper.MedicalRecordMapper;
import com.vinay.hospitalmanagement.repository.DoctorRepository;
import com.vinay.hospitalmanagement.repository.MedicalRecordRepository;
import com.vinay.hospitalmanagement.repository.PatientRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class MedicalRecordServiceImpl implements MedicalRecordService {

    @Autowired
    private MedicalRecordRepository medicalRecordRepository;
    @Autowired
    private DoctorRepository doctorRepository;
    @Autowired
    private PatientRepository patientRepository;

    public MedicalRecordResponse create(MedicalRecordRequest medicalRecordRequest){

        Optional<Patient> patient=patientRepository.findById(medicalRecordRequest.getPatientId());
        if(patient.isEmpty()){
            throw new PatientNotFoundException("Patient not found");
        }

        Optional<Doctor> doctor=doctorRepository.findById(medicalRecordRequest.getDoctorId());

        if(doctor.isEmpty()){
            throw new DoctorNotFoundException("Doctor not found");
        }

        Patient patientEntity=patient.get();
        Doctor doctorEntity=doctor.get();

        MedicalRecord medicalRecord= MedicalRecordMapper.medicalRecordRequestToEntity(medicalRecordRequest,doctorEntity,patientEntity);

        return MedicalRecordMapper.medicalRecordEntityToResponse(medicalRecordRepository.save(medicalRecord));

    }

    public MedicalRecordResponse update(Long recordId,MedicalRecordRequest medicalRecordRequest){

        Optional<MedicalRecord> medicalRecord= medicalRecordRepository.findById(recordId);

        if(medicalRecord.isEmpty()){
            throw new MedicalRecordNotFoundException("Record not found");
        }

        Optional<Patient> patient=patientRepository.findById(medicalRecordRequest.getPatientId());
        if(patient.isEmpty()){
            throw new PatientNotFoundException("Patient not found");
        }

        Optional<Doctor> doctor=doctorRepository.findById(medicalRecordRequest.getDoctorId());
        if(doctor.isEmpty()){
            throw new DoctorNotFoundException("Doctor not found");
        }


        MedicalRecord medicalRecordEntity = medicalRecord.get();

        medicalRecordEntity.setDoctor(doctor.get());
        medicalRecordEntity.setPatient(patient.get());
        medicalRecordEntity.setTreatment(medicalRecordRequest.getTreatment());
        medicalRecordEntity.setDiagnosis(medicalRecordRequest.getDiagnosis());
        medicalRecordEntity.setRecordDate(medicalRecordRequest.getRecordDate());

        return  MedicalRecordMapper.medicalRecordEntityToResponse(medicalRecordRepository.save(medicalRecordEntity));
    }

    public MedicalRecordResponse getById(Long recordId){

        Optional<MedicalRecord> medicalRecord= medicalRecordRepository.findById(recordId);

        if(medicalRecord.isEmpty()){
            throw new MedicalRecordNotFoundException("Record not found");
        }
        return MedicalRecordMapper.medicalRecordEntityToResponse(medicalRecord.get());
    }

    public MedicalRecordResponse delete(Long recordId){
        Optional<MedicalRecord> medicalRecord= medicalRecordRepository.findById(recordId);

        if(medicalRecord.isEmpty()){
            throw new MedicalRecordNotFoundException("Record not found");
        }
        medicalRecordRepository.delete(medicalRecord.get());
        return MedicalRecordMapper.medicalRecordEntityToResponse(medicalRecord.get());
    }
}
