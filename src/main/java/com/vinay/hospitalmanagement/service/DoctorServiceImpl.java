package com.vinay.hospitalmanagement.service;

import com.vinay.hospitalmanagement.dto.DoctorRequest;
import com.vinay.hospitalmanagement.dto.DoctorResponse;
import com.vinay.hospitalmanagement.entity.Doctor;
import com.vinay.hospitalmanagement.exception.DoctorAlreadyExistsException;
import com.vinay.hospitalmanagement.exception.DoctorNotFoundException;
import com.vinay.hospitalmanagement.mapper.DoctorMapper;
import com.vinay.hospitalmanagement.repository.DoctorRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.vinay.hospitalmanagement.entity.Department;
import com.vinay.hospitalmanagement.exception.DepartmentNotFoundException;
import com.vinay.hospitalmanagement.repository.DepartmentRepository;

import javax.swing.text.html.Option;
import java.util.Optional;


@Service
public class DoctorServiceImpl implements DoctorService {

    @Autowired
    private DoctorRepository doctorRepository;

    @Autowired
    private DepartmentRepository departmentRepository;

    public DoctorResponse create(DoctorRequest doctorRequest){


        Optional<Doctor> doctor = doctorRepository.findByDoctorName(doctorRequest.getDoctorName());

        if (doctor.isPresent()) {
            throw new DoctorAlreadyExistsException("Doctor already exists with this name: " + doctorRequest.getDoctorName());
        }

        Optional<Department> department = departmentRepository.findById(doctorRequest.getDepartmentId());

        if (department.isEmpty()) {
            throw new DepartmentNotFoundException("Department not found");
        }

        Department departmentEntity = department.get();

        Doctor doctorEntity = DoctorMapper.doctorRequestToEntity(doctorRequest, departmentEntity);

        Doctor savedDoctor = doctorRepository.save(doctorEntity);

        return DoctorMapper.doctorEntityToResponse(savedDoctor);

    }

    public DoctorResponse update(Long doctorId,DoctorRequest doctorRequest){

        Optional<Doctor> doctor = doctorRepository.findById(doctorId);

        if (doctor.isEmpty()){
            throw new DoctorNotFoundException("Doctor not found");
        }
        Optional<Department> department = departmentRepository.findById(doctorRequest.getDepartmentId());

        if (department.isEmpty()){
            throw new DepartmentNotFoundException("Department not found");
        }


        Doctor doctorEntity = doctor.get();
        Department departmentEntity = department.get();

        doctorEntity.setMobileNumber(doctorRequest.getMobileNumber());
        doctorEntity.setSpecialization(doctorRequest.getSpecialization());
        doctorEntity.setEmail(doctorRequest.getEmail());
        doctorEntity.setDoctorName(doctorRequest.getDoctorName());
        doctorEntity.setDepartment(departmentEntity);

        return DoctorMapper.doctorEntityToResponse(doctorRepository.save(doctorEntity));
    }

    public DoctorResponse delete(Long doctorId){
        Optional<Doctor> doctor = doctorRepository.findById(doctorId);

        if (doctor.isEmpty()){
            throw new DoctorNotFoundException("Doctor not found");
        }
        doctorRepository.delete(doctor.get());
        return DoctorMapper.doctorEntityToResponse(doctor.get());
    }

    public DoctorResponse getById(Long doctorId){
        Optional<Doctor> doctor = doctorRepository.findById(doctorId);

        if (doctor.isEmpty()){
            throw new DoctorNotFoundException("Doctor not found");
        }
        return DoctorMapper.doctorEntityToResponse(doctor.get());
    }
}
