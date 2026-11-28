package com.omnicart.payment.dto.request;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.util.Map;

/**
 * Created by Ranjit Soni on 19-11-2026.
 * Author: ranjitsoni2009@gmail.com
 */

@Getter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CreatePaymentOrderRequestDto {

    private BigDecimal amount;
    private String currency;
    private String receipt;
    private Map<String, String> notes;
}
