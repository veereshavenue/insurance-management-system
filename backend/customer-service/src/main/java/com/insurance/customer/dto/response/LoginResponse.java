package com.insurance.customer.dto.response;

import lombok.Data;

@Data
public class LoginResponse {

    private Long customerId;

    private String email;

    private String message;

    // Later
    // private String token;
}