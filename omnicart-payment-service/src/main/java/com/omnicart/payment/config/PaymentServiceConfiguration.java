package com.omnicart.payment.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.client.RestClient;
import org.springframework.web.client.RestTemplate;

/**
 * Created by Ranjit Soni on 25-11-2026.
 * Author: ranjitsoni2009@gmail.com
 */

@Configuration
public class PaymentServiceConfiguration {

    @Bean
    public RestTemplate restTemplate() {
        return new RestTemplate();
    }
}
