
package com.fuelassist.fuel_assist.controller;

import com.fuelassist.fuel_assist.entity.Payment;
import com.fuelassist.fuel_assist.repository.PaymentRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/payments")
@CrossOrigin(origins = "*")
public class PaymentController {

    @Autowired
    private PaymentRepository paymentRepository;

    // 1. CREATE PAYMENT RECORD
    @PostMapping("/add")
    public Payment addPayment(@RequestBody Payment payment) {

        payment.setPaymentStatus("PENDING");

        return paymentRepository.save(payment);
    }

    // 2. GET ALL PAYMENTS
    @GetMapping
    public List<Payment> getAllPayments() {

        return paymentRepository.findAll();
    }

    // 3. GET PAYMENT BY ID
    @GetMapping("/{id}")
    public Payment getPaymentById(@PathVariable Long id) {

        return paymentRepository.findById(id)
                .orElse(null);
    }

    // 4. GET PAYMENTS BY USER ID
    @GetMapping("/user/{userId}")
    public List<Payment> getPaymentsByUser(
            @PathVariable Long userId) {

        return paymentRepository.findByUserId(userId);
    }

    // 5. GET PAYMENTS BY REQUEST ID
    @GetMapping("/request/{requestId}")
    public List<Payment> getPaymentsByRequest(
            @PathVariable Long requestId) {

        return paymentRepository.findByRequestId(requestId);
    }

    // 6. UPDATE PAYMENT STATUS
    @PutMapping("/{id}/status")
    public Payment updatePaymentStatus(
            @PathVariable Long id,
            @RequestParam String status) {

        Payment payment = paymentRepository.findById(id)
                .orElse(null);

        if (payment == null) {
            return null;
        }

        payment.setPaymentStatus(status.toUpperCase());

        return paymentRepository.save(payment);
    }

    // 7. DELETE PAYMENT
    @DeleteMapping("/{id}")
    public String deletePayment(@PathVariable Long id) {

        if (!paymentRepository.existsById(id)) {
            return "Payment not found!";
        }

        paymentRepository.deleteById(id);

        return "Payment deleted successfully!";
    }
}
