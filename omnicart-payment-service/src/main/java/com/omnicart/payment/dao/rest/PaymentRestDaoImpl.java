package com.omnicart.payment.dao.rest;

import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

import java.util.Map;

/**
 * Created by Ranjit Soni on 25-11-2026.
 * Author: ranjitsoni2009@gmail.com
 */

@Component
@RequiredArgsConstructor
public class PaymentRestDaoImpl<T, R> {

    private final RestTemplate restTemplate;

    public ResponseEntity<R> callDownstream(String apiEndpoint, HttpMethod httpMethod, Map<String, String> headerParameter, T requestBody, Class<R> responseType) {
        HttpHeaders httpHeaders = new HttpHeaders();
        httpHeaders.setAll(headerParameter);
        HttpEntity<T> requestEntity = new HttpEntity<>(requestBody, httpHeaders);
        ResponseEntity<R> responseEntity=  restTemplate.exchange(apiEndpoint, httpMethod, requestEntity, responseType);
        return responseEntity;
    }
}