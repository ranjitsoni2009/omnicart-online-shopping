package com.omnicart.payment.service.impl;

import com.omnicart.payment.adapter.PaymentGatewayAdapter;
import com.omnicart.payment.dto.request.CreatePaymentOrderRequestDto;
import com.omnicart.payment.dto.request.PaymentOrderResponseDto;
import com.omnicart.payment.entity.PaymentOrder;
import com.omnicart.payment.repo.IPaymentRepo;
import com.omnicart.payment.service.IPaymentService;
import lombok.RequiredArgsConstructor;
import org.jspecify.annotations.NonNull;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.Objects;

/**
 * Created by Ranjit Soni on 25-11-2026.
 * Author: ranjitsoni2009@gmail.com
 */
@Service
@RequiredArgsConstructor
public class PaymentServiceImpl implements IPaymentService {

    private final PaymentGatewayAdapter paymentGatewayAdapter;
    private final IPaymentRepo paymentRepo;

    @Override
    public PaymentOrderResponseDto initiatePayment(CreatePaymentOrderRequestDto requestDto) {
        PaymentOrder paymentOrder = paymentGatewayAdapter.initiatePayment(requestDto);
        if (Objects.nonNull(paymentOrder)) {
            paymentOrder = paymentRepo.save(paymentOrder);
            return getPaymentOrderResponseDto(paymentOrder);
        }
        return null;
    }

    private static @NonNull PaymentOrderResponseDto getPaymentOrderResponseDto(PaymentOrder paymentOrder) {
        PaymentOrderResponseDto responseDto = new PaymentOrderResponseDto();
        responseDto.setId(paymentOrder.getId());
        responseDto.setOrderNumber(paymentOrder.getOrderId());
        responseDto.setPaymentOrderId(paymentOrder.getPaymentOrderId());
        responseDto.setAmount(paymentOrder.getAmount());
        responseDto.setAmountDue(paymentOrder.getAmountDue());
        responseDto.setAmountPaid(paymentOrder.getAmountPaid());
        responseDto.setAttempts(paymentOrder.getAttempts());
        responseDto.setCreatedAt(Instant.from(paymentOrder.getCreatedAt()));
        responseDto.setCurrency(paymentOrder.getCurrency());
        responseDto.setStatus(paymentOrder.getStatus());
        return responseDto;
    }

    @Override
    public PaymentOrderResponseDto getPaymentOrder(String paymentOrderId) {
        PaymentOrder paymentOrder = paymentGatewayAdapter.getPaymentOrder(paymentOrderId);
        if (Objects.nonNull(paymentOrder)) {
            return getPaymentOrderResponseDto(paymentOrder);
        }
        return null;
    }
}
