package com.vinay.hospitalmanagement.mapper;

import com.vinay.hospitalmanagement.dto.AppointmentRequest;
import com.vinay.hospitalmanagement.dto.AppointmentResponse;
import com.vinay.hospitalmanagement.dto.BillingRequest;
import com.vinay.hospitalmanagement.dto.BillingResponse;
import com.vinay.hospitalmanagement.entity.Appointment;
import com.vinay.hospitalmanagement.entity.Billing;
import com.vinay.hospitalmanagement.entity.Patient;

public class BillingMapper {
    public static Billing billingRequestToEntity(BillingRequest billingRequest, Patient patient){

        Billing billing = new Billing();

        billing.setBillDate(billingRequest.getBillDate());
        billing.setBillStatus(billingRequest.getBillStatus());
        billing.setPatient(patient);
        billing.setTotalAmount(billingRequest.getTotalAmount());

        return billing;

    }

    public static BillingResponse billingEntityToResponse(Billing billing){
        BillingResponse billingResponse = new BillingResponse();

        billingResponse.setBillId(billing.getBillId());
        billingResponse.setBillDate(billing.getBillDate());
        billingResponse.setBillStatus(billing.getBillStatus());
        billingResponse.setPatientId(billing.getPatient().getPatientId());
        billingResponse.setTotalAmount(billing.getTotalAmount());

        return billingResponse;

    }
}
