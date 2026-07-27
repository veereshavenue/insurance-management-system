package com.insurance.customer.dto.response;

import lombok.Data;

@Data
public class CustomerResponse {

    private Long customerId;

    private String firstName;

    private String lastName;

    private String email;

    private String mobile;

}