package com.omnicart.payment.entity;

import jakarta.persistence.Column;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.SuperBuilder;

/**
 * Created by Ranjit Soni on 28-11-2026.
 * Author: ranjitsoni2009@gmail.com
 */

@Getter
@Setter
@SuperBuilder
@NoArgsConstructor
@AllArgsConstructor
public class PaymentOrder extends BaseEntity {

    @Column(name = "order_id")
    private String orderId;

    @Column(name = "payment_order_id")
    private String paymentOrderId;

    @Column(name = "amount")
    private int amount;

    @Column(name = "amount_due")
    private int amountDue;

    @Column(name = "amount_paid")
    private int amountPaid;

    @Column(name = "attempts")
    private int attempts;

    @Column(name = "currency")
    private String currency;

    @Column(name = "entity")
    private String entity;

    @Column(name = "notes")
    private String notes;

    @Column(name = "receipt")
    private String receipt;

    @Column(name = "status")
    private String status;
}