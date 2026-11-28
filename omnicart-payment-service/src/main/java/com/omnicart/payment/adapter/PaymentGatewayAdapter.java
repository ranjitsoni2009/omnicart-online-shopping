package com.omnicart.payment.adapter;

import com.omnicart.payment.dto.request.CreatePaymentOrderRequestDto;
import com.omnicart.payment.entity.PaymentOrder;

/**
 * Created by Ranjit Soni on 25-11-2026.
 * Author: ranjitsoni2009@gmail.com
 */
public interface PaymentGatewayAdapter {

    PaymentOrder initiatePayment(CreatePaymentOrderRequestDto requestDto);

    PaymentOrder getPaymentOrder(String paymentOrderId);
}
