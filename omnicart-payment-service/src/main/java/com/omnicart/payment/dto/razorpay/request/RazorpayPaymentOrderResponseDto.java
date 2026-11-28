package com.omnicart.payment.dto.razorpay.request;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import org.json.JSONObject;

/**
 * Created by Ranjit Soni on 19-11-2026.
 * Author: ranjitsoni2009@gmail.com
 */

@Getter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class RazorpayPaymentOrderResponseDto {

    private int amount;
    private int amount_due;
    private int amount_paid;
    private int attempts;
    private long created_at;
    private String currency;
    private String entity;
    private String id;
    private JSONObject notes;
    private String offer_id;
    private String receipt;
    private String status;
}
