package com.insuranc.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.insuranc.entity.Payment;
import com.insuranc.service.PaymentService;

@RestController
@RequestMapping("/payments")
public class PaymentController {

    @Autowired
    private PaymentService paymentService;

    @PostMapping
    public Payment addPayment(@jakarta.validation.Valid @RequestBody Payment payment) {
        return paymentService.savePayment(payment);
    }

    @GetMapping
    public List<Payment> getAllPayments() {
        return paymentService.getAllPayments();
    }
    @GetMapping("/policy/{policyNum}")
    public List<Payment> getPaymentsByPolicyNum(@PathVariable String policyNum) {
        return paymentService.getPaymentsByPolicyNum(policyNum);
    }

    @GetMapping("/{paymentNum}")
    public Payment getPaymentById(@PathVariable String paymentNum) {
        return paymentService.getPaymentById(paymentNum);
    }
}