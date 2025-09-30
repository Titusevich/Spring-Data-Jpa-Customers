package org.example.app.dto;

import org.example.app.entity.Customer;
import org.springframework.http.HttpStatus;

import java.util.Collections;
import java.util.List;

public record CustomerDtoGetListResponse(
        int statusCode,
        String reasonPhrase,
        boolean success,
        String message,
        List<Customer> list) {

    public static final String SUCCESS_MESSAGE = "Customer list has been fetched successfully.";
    public static final String FAILURE_MESSAGE = "Customer list has not been found!";

    public static CustomerDtoGetListResponse of(boolean isListEmpty, List<Customer> list) {
        return isListEmpty ?
                new CustomerDtoGetListResponse(
                        HttpStatus.NOT_FOUND.value(),
                        HttpStatus.NOT_FOUND.getReasonPhrase(),
                        false, FAILURE_MESSAGE, Collections.emptyList()) :
                new CustomerDtoGetListResponse(
                        HttpStatus.OK.value(),
                        HttpStatus.OK.getReasonPhrase(),
                        true, SUCCESS_MESSAGE, list);
    }
}
