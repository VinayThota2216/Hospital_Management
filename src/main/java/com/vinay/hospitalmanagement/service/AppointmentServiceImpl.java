package com.vinay.hospitalmanagement.service;

import com.vinay.hospitalmanagement.dto.AppointmentRequest;
import com.vinay.hospitalmanagement.dto.AppointmentResponse;
import com.vinay.hospitalmanagement.entity.Appointment;
import com.vinay.hospitalmanagement.entity.Doctor;
import com.vinay.hospitalmanagement.entity.Patient;
import com.vinay.hospitalmanagement.exception.AppointmentNotFoundException;
import com.vinay.hospitalmanagement.exception.DoctorNotFoundException;
import com.vinay.hospitalmanagement.exception.PatientNotFoundException;
import com.vinay.hospitalmanagement.mapper.AppointmentMapper;

import com.vinay.hospitalmanagement.repository.AppointmentRepository;
import com.vinay.hospitalmanagement.repository.DoctorRepository;
import com.vinay.hospitalmanagement.repository.PatientRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class AppointmentServiceImpl implements AppointmentService {

    @Autowired
    private AppointmentRepository appointmentRepository;
    @Autowired
    private PatientRepository patientRepository;
    @Autowired
    private DoctorRepository doctorRepository;



    public AppointmentResponse create(AppointmentRequest appointmentRequest){



        Optional<Patient> patient=patientRepository.findById(appointmentRequest.getPatientId());

        if(patient.isEmpty()){
            throw new PatientNotFoundException("Patient not found");
        }

        Optional<Doctor> doctor=doctorRepository.findById(appointmentRequest.getDoctorId());

        if(doctor.isEmpty()){
            throw new DoctorNotFoundException("Doctor not found");
        }

        Doctor doctorEntity = doctor.get();
        Patient patientEntity = patient.get();


        Appointment appointment= AppointmentMapper.appointmentRequestToEntity(appointmentRequest,patientEntity,doctorEntity);

        return AppointmentMapper.appointmentEntityToResponse(appointmentRepository.save(appointment));

    }

    public AppointmentResponse update(Long appointmentId, AppointmentRequest appointmentRequest) {

        Optional<Appointment> appointment = appointmentRepository.findById(appointmentId);

        if(appointment.isEmpty()){
            throw new AppointmentNotFoundException("appointment not found");
        }

        Optional<Patient> patient=patientRepository.findById(appointmentRequest.getPatientId());

        if(patient.isEmpty()){
            throw new PatientNotFoundException("Patient not found");
        }

        Optional<Doctor> doctor=doctorRepository.findById(appointmentRequest.getDoctorId());

        if(doctor.isEmpty()){
            throw new DoctorNotFoundException("Doctor not found");
        }



        Appointment appointmentEntity = appointment.get();

        appointmentEntity.setPatient(patient.get());
        appointmentEntity.setAppointmentDate(appointmentRequest.getAppointmentDate());
        appointmentEntity.setStatus(appointmentRequest.getStatus());
        appointmentEntity.setDoctor(doctor.get());
        appointmentEntity.setReason(appointmentRequest.getReason());


        return AppointmentMapper.appointmentEntityToResponse(appointmentRepository.save(appointmentEntity));


    }

    public AppointmentResponse delete(Long appointmentId){
        Optional<Appointment> appointment = appointmentRepository.findById(appointmentId);

        if(appointment.isEmpty()){
            throw new AppointmentNotFoundException("appointment not found");
        }

        Appointment appointmentEntity = appointment.get();

        appointmentRepository.delete(appointmentEntity);

        return AppointmentMapper.appointmentEntityToResponse(appointmentEntity);


    }

    public AppointmentResponse getById(Long appointmentId){

        Optional<Appointment> appointment = appointmentRepository.findById(appointmentId);

        if(appointment.isEmpty()){
            throw new AppointmentNotFoundException("appointment not found");
        }

        return AppointmentMapper.appointmentEntityToResponse(appointment.get());
    }
}
