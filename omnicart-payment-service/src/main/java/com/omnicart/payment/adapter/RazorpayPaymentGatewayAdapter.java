package com.omnicart.payment.adapter;

import com.omnicart.payment.dao.rest.PaymentRestDaoImpl;
import com.omnicart.payment.dto.razorpay.request.PaymentOrderCreateRequestDto;
import com.omnicart.payment.dto.request.CreatePaymentOrderRequestDto;
import com.omnicart.payment.dto.razorpay.request.RazorpayPaymentOrderResponseDto;
import com.omnicart.payment.entity.PaymentOrder;
import lombok.RequiredArgsConstructor;
import org.json.JSONObject;
import org.jspecify.annotations.NonNull;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;

import java.time.Instant;
import java.util.*;

/**
 * Created by Ranjit Soni on 25-11-2026.
 * Author: ranjitsoni2009@gmail.com
 */
@Component
@RequiredArgsConstructor
public class RazorpayPaymentGatewayAdapter implements PaymentGatewayAdapter {

    private final String BASE_URL = "https://api.razorpay.com";
    private final String CREATE_ORDER_URI = "/v1/orders";
    private final String GET_ORDER_URI = "/v1/orders/";

    @Value("${razorpay.api-key}")
    private final String apiKey;

    @Value("${razorpay.secret-key}")
    private final String secretKey;

    private final PaymentRestDaoImpl paymentRestDao;

    @Override
    public PaymentOrder initiatePayment(CreatePaymentOrderRequestDto requestDto) {
        Map<String, String> headerMap = createHeaderMap();

        JSONObject jsonObject = new JSONObject();
        requestDto.getNotes().entrySet().stream().forEach(entry -> jsonObject.put(entry.getKey(), entry.getValue()));

        PaymentOrderCreateRequestDto paymentOrderCreateRequestDto = PaymentOrderCreateRequestDto.builder()
                .amount(requestDto.getAmount())
                .currency(requestDto.getCurrency())
                .receipt(requestDto.getReceipt())
                .notes(jsonObject)
                .build();


        ResponseEntity<RazorpayPaymentOrderResponseDto> responseDtoResponseEntity = paymentRestDao.callDownstream(BASE_URL.concat(CREATE_ORDER_URI), HttpMethod.POST,
                headerMap, paymentOrderCreateRequestDto, RazorpayPaymentOrderResponseDto.class);
        RazorpayPaymentOrderResponseDto dto = responseDtoResponseEntity.getBody();
        if (Objects.isNull(dto)) {
            throw new RuntimeException("Payment Order Creation Response is null for OrderNumber : " + requestDto.getNotes().get("order_number"));
        }

        Instant creationTime = Instant.ofEpochMilli(dto.getCreated_at());

        return PaymentOrder.builder()
                .paymentOrderId(dto.getId())
                .amount(dto.getAmount())
                .amountDue(dto.getAmount_due())
                .amountPaid(dto.getAmount_paid())
                .attempts(dto.getAttempts())
                .currency(dto.getCurrency())
                .entity(dto.getEntity())
                .notes(dto.getNotes().toString())
                .createdAt(creationTime)
                .updatedAt(creationTime)
                .build();
    }

    @Override
    public PaymentOrder getPaymentOrder(String paymentOrderId) {
        ResponseEntity<RazorpayPaymentOrderResponseDto> responseDtoResponseEntity =
                paymentRestDao.callDownstream(BASE_URL.concat(GET_ORDER_URI).concat(paymentOrderId), HttpMethod.GET, createHeaderMap(), null,
                        RazorpayPaymentOrderResponseDto.class);
        RazorpayPaymentOrderResponseDto dto = responseDtoResponseEntity.getBody();
        if (Objects.isNull(dto)) {
            throw new RuntimeException("Payment Order Response is null for PaymentOrderId : " + paymentOrderId);
        }

        Instant creationTime = Instant.ofEpochMilli(dto.getCreated_at());

        return PaymentOrder.builder()
                .paymentOrderId(dto.getId())
                .amount(dto.getAmount())
                .amountDue(dto.getAmount_due())
                .amountPaid(dto.getAmount_paid())
                .attempts(dto.getAttempts())
                .currency(dto.getCurrency())
                .entity(dto.getEntity())
                .notes(dto.getNotes().toString())
                .createdAt(creationTime)
                .updatedAt(creationTime)
                .build();
    }

    private @NonNull Map<String, String> createHeaderMap() {
        Map<String, String> headerMap = new HashMap<>();
        String credentials = apiKey+":"+secretKey;
        String encodedCredentials = Base64.getEncoder().encodeToString(credentials.getBytes());
        String authorization = "Basic " + encodedCredentials;

        headerMap.put("Authorization", authorization);
        headerMap.put("CorrelationId", UUID.randomUUID().toString());
        headerMap.put("TraceabilityId", "12345");
        headerMap.put("Content-Type", "application/json");
        return headerMap;
    }
}
