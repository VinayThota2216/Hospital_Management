package com.vinay.hospitalmanagement.service;

import com.vinay.hospitalmanagement.dto.PaymentRequest;
import com.vinay.hospitalmanagement.dto.PaymentResponse;
import com.vinay.hospitalmanagement.entity.Billing;
import com.vinay.hospitalmanagement.entity.Patient;
import com.vinay.hospitalmanagement.entity.Payment;
import com.vinay.hospitalmanagement.exception.BillNotFoundException;
import com.vinay.hospitalmanagement.exception.PaymentNotFoundException;
import com.vinay.hospitalmanagement.mapper.PaymentMapper;
import com.vinay.hospitalmanagement.repository.BillingRepository;
import com.vinay.hospitalmanagement.repository.PaymentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class PaymentServiceImpl implements PaymentService{

    @Autowired
    private PaymentRepository paymentRepository;

    @Autowired
    private BillingRepository billingRepository;


    public PaymentResponse create(PaymentRequest paymentRequest){

        Optional<Billing> billing=billingRepository.findById(paymentRequest.getBillId());

        if(billing.isEmpty()){
            throw new BillNotFoundException("Billing not found");
        }

        Billing billingEntity=billing.get();

        Payment payment= PaymentMapper.paymentRequestToEntity(paymentRequest,billingEntity);

        return PaymentMapper.paymentEntityToResponse(paymentRepository.save(payment));

    }

    public PaymentResponse getById(Long paymentId){

        Optional<Payment> payment=paymentRepository.findById(paymentId);

        if(payment.isEmpty()){
            throw new PaymentNotFoundException("Payment not found");
        }
        return PaymentMapper.paymentEntityToResponse(payment.get());

    }

    public PaymentResponse update(Long paymentId,PaymentRequest paymentRequest){

        Optional<Payment> payment=paymentRepository.findById(paymentId);

        if(payment.isEmpty()){
            throw new PaymentNotFoundException("Payment not found");
        }

        Optional<Billing> billing=billingRepository.findById(paymentRequest.getBillId());

        if(billing.isEmpty()){
            throw new BillNotFoundException("Billing not found");
        }


        Payment paymentEntity=payment.get();

        paymentEntity.setBilling(billing.get());
        paymentEntity.setPaymentStatus(paymentRequest.getPaymentStatus());
        paymentEntity.setPaymentMethod(paymentRequest.getPaymentMethod());
        paymentEntity.setAmount(paymentRequest.getAmount());

        return PaymentMapper.paymentEntityToResponse(paymentRepository.save(paymentEntity));

    }

    public PaymentResponse delete(Long paymentId){

        Optional<Payment> payment=paymentRepository.findById(paymentId);

        if(payment.isEmpty()){
            throw new PaymentNotFoundException("Payment not found");
        }
        paymentRepository.delete(payment.get());
        return PaymentMapper.paymentEntityToResponse(payment.get());
    }
}
