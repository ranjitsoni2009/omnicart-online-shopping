package com.omnicart.payment.repo;

import com.omnicart.payment.entity.PaymentOrder;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

/**
 * Created by Ranjit Soni on 28-11-2026.
 * Author: ranjitsoni2009@gmail.com
 */
@Repository
public interface IPaymentRepo extends JpaRepository<PaymentOrder, String> {
    
}
