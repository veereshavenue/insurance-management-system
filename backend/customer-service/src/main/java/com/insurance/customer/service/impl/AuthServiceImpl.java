package com.insurance.customer.service.impl;

import com.insurance.customer.dto.request.LoginRequest;
import com.insurance.customer.dto.request.RegisterRequest;
import com.insurance.customer.dto.response.LoginResponse;
import com.insurance.customer.dto.response.RegisterResponse;
import com.insurance.customer.entity.Customer;
import com.insurance.customer.repository.CustomerRepository;
import com.insurance.customer.service.AuthService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthServiceImpl implements AuthService {

    private final CustomerRepository customerRepository;

    @Override
    public RegisterResponse register(RegisterRequest request) {

        // Check if email already exists
        if (customerRepository.existsByEmail(request.getEmail())) {
            throw new RuntimeException("Email already exists");
        }

        // Check if mobile already exists
        if (customerRepository.existsByMobile(request.getMobile())) {
            throw new RuntimeException("Mobile number already exists");
        }

        Customer customer = new Customer();
        customer.setFirstName(request.getFirstName());
        customer.setLastName(request.getLastName());
        customer.setEmail(request.getEmail());
        customer.setMobile(request.getMobile());

        // TODO: Encode password using BCrypt later
        customer.setPassword(request.getPassword());

        customerRepository.save(customer);

        RegisterResponse response = new RegisterResponse();
        response.setCustomerId(customer.getId());
        response.setFirstName(customer.getFirstName());
        response.setLastName(customer.getLastName());
        response.setEmail(customer.getEmail());

        return response;
    }

    @Override
    public LoginResponse login(LoginRequest request) {

        Customer customer = customerRepository.findByEmail(request.getEmail())
                .orElseThrow(() -> new RuntimeException("Invalid email or password"));

        // TODO: Replace with BCrypt password matching
        if (!customer.getPassword().equals(request.getPassword())) {
            throw new RuntimeException("Invalid email or password");
        }

        LoginResponse response = new LoginResponse();
        response.setCustomerId(customer.getId());
        response.setEmail(customer.getEmail());
        response.setMessage("Login Successful");

        return response;
    }
}