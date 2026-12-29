package com.vinay.hospitalmanagement.service;

import com.vinay.hospitalmanagement.dto.BillingRequest;
import com.vinay.hospitalmanagement.dto.BillingResponse;
import com.vinay.hospitalmanagement.entity.Billing;
import com.vinay.hospitalmanagement.entity.Patient;
import com.vinay.hospitalmanagement.exception.BillNotFoundException;
import com.vinay.hospitalmanagement.exception.PatientNotFoundException;
import com.vinay.hospitalmanagement.mapper.BillingMapper;
import com.vinay.hospitalmanagement.repository.BillingRepository;
import com.vinay.hospitalmanagement.repository.PatientRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class BillingServiceImpl implements BillingService {

    @Autowired
    private BillingRepository billingRepository;

    @Autowired
    private PatientRepository patientRepository;

    public BillingResponse create(BillingRequest billingRequest){

        Optional<Patient> patient = patientRepository.findById(billingRequest.getPatientId());
        if(patient.isEmpty()){
            throw new PatientNotFoundException("Patient Not Found");
        }

        Patient patientEntity = patient.get();

        Billing billing= BillingMapper.billingRequestToEntity(billingRequest,patientEntity);

        return BillingMapper.billingEntityToResponse(billingRepository.save(billing));

    }

    public BillingResponse update(Long billingId,BillingRequest billingRequest){

        Optional<Billing> billing=billingRepository.findById(billingId);

        if (billing.isEmpty()){
            throw new BillNotFoundException("Billing not found");
        }

        Optional<Patient> patient = patientRepository.findById(billingRequest.getPatientId());
        if (patient.isEmpty()){
            throw new PatientNotFoundException("Patient Not Found");
        }


        Billing billingEntity= billing.get();

        billingEntity.setPatient(patient.get());
        billingEntity.setBillDate(billingRequest.getBillDate());
        billingEntity.setBillStatus(billingRequest.getBillStatus());
        billingEntity.setTotalAmount(billingRequest.getTotalAmount());

        return BillingMapper.billingEntityToResponse(billingRepository.save(billingEntity));

    }

    public BillingResponse delete(Long billingId){


        Optional<Billing> billing=billingRepository.findById(billingId);

        if (billing.isEmpty()){
            throw new BillNotFoundException("Billing not found");
        }

        Billing billingEntity= billing.get();
        billingRepository.delete(billingEntity);
        return BillingMapper.billingEntityToResponse(billingEntity);

    }

    public BillingResponse getById(Long billingId){

        Optional<Billing> billing=billingRepository.findById(billingId);

        if (billing.isEmpty()){
            throw new BillNotFoundException("Billing not found");
        }

        return BillingMapper.billingEntityToResponse(billing.get());
    }
}
