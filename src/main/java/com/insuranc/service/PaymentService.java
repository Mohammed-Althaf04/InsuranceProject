package com.insuranc.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.insuranc.entity.Payment;
import com.insuranc.exception.ResourceNotFoundException;
import com.insuranc.repository.PaymentRepository;

@Service
public class PaymentService {

    @Autowired
    private PaymentRepository paymentRepository;

    public Payment savePayment(Payment payment) {
        return paymentRepository.save(payment);
    }

    public List<Payment> getAllPayments() {
        return paymentRepository.findAll();
    }

    public Payment getPaymentById(String paymentNum) {
        return paymentRepository.findById(paymentNum)
                .orElseThrow(() ->
                    new ResourceNotFoundException("Payment not found with ID: " + paymentNum));
    }
    public List<Payment> getPaymentsByPolicyNum(String policyNum) {
        return paymentRepository.findPaymentsByPolicyNum(policyNum);
    }
}