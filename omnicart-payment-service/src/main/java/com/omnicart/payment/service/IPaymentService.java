package com.omnicart.payment.service;

import com.omnicart.payment.dto.request.CreatePaymentOrderRequestDto;
import com.omnicart.payment.dto.request.PaymentOrderResponseDto;

public interface IPaymentService {

    PaymentOrderResponseDto initiatePayment(CreatePaymentOrderRequestDto requestDto);

    PaymentOrderResponseDto getPaymentOrder(String paymentOrderId);
}
