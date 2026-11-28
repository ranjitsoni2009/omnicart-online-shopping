package com.omnicart.payment.dto.request;

import lombok.Getter;
import lombok.Setter;
import org.json.JSONObject;

import java.time.Instant;

/**
 * Created by Ranjit Soni on 28-11-2026.
 * Author: ranjitsoni2009@gmail.com
 */
@Getter
@Setter
public class PaymentOrderResponseDto {

    private long id;
    private String orderNumber;
    private String paymentOrderId;
    private int amount;
    private int amountDue;
    private int amountPaid;
    private int attempts;
    private long created_at;
    private String currency;
    private String status;
    private Instant createdAt;
}
