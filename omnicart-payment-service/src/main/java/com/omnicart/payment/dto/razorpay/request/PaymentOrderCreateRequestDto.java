package com.omnicart.payment.dto.razorpay.request;

import lombok.*;
import org.json.JSONObject;

import java.math.BigDecimal;
import java.util.Map;

/**
 * Created by Ranjit Soni on 28-11-2026.
 * Author: ranjitsoni2009@gmail.com
 */

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class PaymentOrderCreateRequestDto {

    private BigDecimal amount;
    private String currency;
    private String receipt;
    private JSONObject notes;

}
