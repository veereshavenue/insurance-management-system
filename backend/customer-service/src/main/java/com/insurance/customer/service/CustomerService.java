package com.insurance.customer.service;

import com.insurance.customer.dto.request.RegisterRequest;
import com.insurance.customer.dto.request.UpdateCustomerRequest;
import com.insurance.customer.dto.response.CustomerResponse;

import java.util.List;

public interface CustomerService {

    CustomerResponse createCustomer(RegisterRequest request);

    CustomerResponse getCustomerById(Long id);

    List<CustomerResponse> getAllCustomers();

    CustomerResponse updateCustomer(Long id, UpdateCustomerRequest request);

    void deleteCustomer(Long id);

}