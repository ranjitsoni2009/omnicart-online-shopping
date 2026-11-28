package com.omnicart.payment.controller;

import com.omnicart.payment.dto.request.CreatePaymentOrderRequestDto;
import com.omnicart.payment.dto.razorpay.request.RazorpayPaymentOrderResponseDto;
import com.omnicart.payment.dto.request.PaymentOrderResponseDto;
import com.omnicart.payment.service.IPaymentService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

/**
 * Created by Ranjit Soni on 19-11-2026.
 * Author: ranjitsoni2009@gmail.com
 */
@RestController
@RequestMapping("/api/payments")
@RequiredArgsConstructor
public class PaymentController {

    private final IPaymentService paymentService;

    @PostMapping
    public ResponseEntity<PaymentOrderResponseDto> initiatePayment(@RequestBody CreatePaymentOrderRequestDto createPaymentOrderRequestDto) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(paymentService.initiatePayment(createPaymentOrderRequestDto));
    }

    @GetMapping("/{orderId}")
    public ResponseEntity<PaymentOrderResponseDto> getPaymentOrder(@PathVariable("orderId") String paymentOrderId) {
        return ResponseEntity.ok(paymentService.getPaymentOrder(paymentOrderId));
    }

    @PutMapping
    public ResponseEntity<RazorpayPaymentOrderResponseDto> verifyPayment() {
        return null;
    }

    @GetMapping
    public ResponseEntity<RazorpayPaymentOrderResponseDto> paymentCallback() {
        return null;
    }

    @PostMapping("/refunds")
    public ResponseEntity<RazorpayPaymentOrderResponseDto> initiateRefund() {
        return null;
    }

}
