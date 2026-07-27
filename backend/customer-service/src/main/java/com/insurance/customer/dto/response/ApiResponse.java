package com.insurance.customer.dto.response;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
@JsonInclude(JsonInclude.Include.NON_NULL)
public class ApiResponse<T> {

    private LocalDateTime timestamp;

    private Integer status;

    private Boolean success;

    private String message;

    private T data;

    /**
     * Constructor used for successful responses.
     */
    public ApiResponse(Integer status,
                       Boolean success,
                       String message,
                       T data) {

        this.timestamp = LocalDateTime.now();
        this.status = status;
        this.success = success;
        this.message = message;
        this.data = data;
    }

    /**
     * Constructor used when there is no data to return.
     */
    public ApiResponse(Integer status,
                       Boolean success,
                       String message) {

        this.timestamp = LocalDateTime.now();
        this.status = status;
        this.success = success;
        this.message = message;
    }

}