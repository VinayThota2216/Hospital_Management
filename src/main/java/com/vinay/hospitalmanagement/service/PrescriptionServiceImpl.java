package com.vinay.hospitalmanagement.service;

import com.vinay.hospitalmanagement.dto.PrescriptionRequest;
import com.vinay.hospitalmanagement.dto.PrescriptionResponse;
import com.vinay.hospitalmanagement.entity.Doctor;
import com.vinay.hospitalmanagement.entity.Patient;
import com.vinay.hospitalmanagement.entity.Prescription;
import com.vinay.hospitalmanagement.exception.DoctorNotFoundException;
import com.vinay.hospitalmanagement.exception.PatientNotFoundException;
import com.vinay.hospitalmanagement.exception.PrescriptionNotFoundException;
import com.vinay.hospitalmanagement.mapper.PrescriptionMapper;
import com.vinay.hospitalmanagement.repository.DoctorRepository;
import com.vinay.hospitalmanagement.repository.PatientRepository;
import com.vinay.hospitalmanagement.repository.PrescriptionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class PrescriptionServiceImpl implements PrescriptionService {

    @Autowired
    private PrescriptionRepository prescriptionRepository;

    @Autowired
    private PatientRepository patientRepository;
    @Autowired
    private DoctorRepository doctorRepository;


    public PrescriptionResponse create(PrescriptionRequest prescriptionRequest){

        Optional<Patient> patient = patientRepository.findById(prescriptionRequest.getPatientId());

        if (patient.isEmpty()){
            throw new PatientNotFoundException("Patient not found");
        }

        Optional<Doctor> doctor = doctorRepository.findById(prescriptionRequest.getDoctorId());

        if (doctor.isEmpty()){
            throw new DoctorNotFoundException("Doctor not found");
        }

        Doctor doctorEntity = doctor.get();
        Patient patientEntity = patient.get();

        Prescription prescription= PrescriptionMapper.prescriptionRequestToEntity(prescriptionRequest,doctorEntity,patientEntity);

        return PrescriptionMapper.prescriptionEntityToResponse(prescriptionRepository.save(prescription));

    }

    public PrescriptionResponse getById(Long prescriptionId){

        Optional<Prescription> prescription = prescriptionRepository.findById(prescriptionId);

        if(prescription.isEmpty()){
            throw new PrescriptionNotFoundException("Prescription not found");
        }
        return PrescriptionMapper.prescriptionEntityToResponse(prescription.get());
    }

    public PrescriptionResponse delete(Long prescriptionId){

        Optional<Prescription> prescription = prescriptionRepository.findById(prescriptionId);

        if(prescription.isEmpty()){
            throw new PrescriptionNotFoundException("Prescription not found");
        }
        prescriptionRepository.delete(prescription.get());
        return PrescriptionMapper.prescriptionEntityToResponse(prescription.get());
    }

    public PrescriptionResponse update(Long prescriptionId,PrescriptionRequest prescriptionRequest){

        Optional<Prescription> prescription = prescriptionRepository.findById(prescriptionId);

        if(prescription.isEmpty()){
            throw new PrescriptionNotFoundException("Prescription not found");
        }

        Optional<Patient> patient = patientRepository.findById(prescriptionRequest.getPatientId());
        if(patient.isEmpty()){
            throw new PatientNotFoundException("Patient not found");
        }

        Optional<Doctor> doctor = doctorRepository.findById(prescriptionRequest.getDoctorId());
        if(doctor.isEmpty()){
            throw new DoctorNotFoundException("Doctor not found");
        }


        Prescription prescriptionEntity = prescription.get();

        prescriptionEntity.setDoctor(doctor.get());
        prescriptionEntity.setPatient(patient.get());
        prescriptionEntity.setMedicineDetails(prescriptionRequest.getMedicineDetails());
        prescriptionEntity.setPrescriptionDate(prescriptionRequest.getPrescriptionDate());

        return PrescriptionMapper.prescriptionEntityToResponse(prescriptionRepository.save(prescriptionEntity));

    }
}
