package org.example.app.dto;

import org.example.app.entity.Customer;
import org.springframework.http.HttpStatus;

public record CustomerDtoGetByIdResponse(
        int statusCode,
        String reasonPhrase,
        boolean success,
        String message,
        Customer customer) {

    private static final String SUCCESS_MESSAGE =
            "Customer with id %s has been fetched successfully.";
    private static final String FAILURE_MESSAGE =
            "Customer with id %s has not been fetched!";

    public static CustomerDtoGetByIdResponse of(Long id, boolean isCustomerFound,
                                                Customer customer) {
        return isCustomerFound ?
                new CustomerDtoGetByIdResponse(
                        HttpStatus.OK.value(),
                        HttpStatus.OK.getReasonPhrase(),
                        true, SUCCESS_MESSAGE.formatted(id), customer) :
                new CustomerDtoGetByIdResponse(
                        HttpStatus.NO_CONTENT.value(),
                        HttpStatus.NO_CONTENT.getReasonPhrase(),
                        false, FAILURE_MESSAGE.formatted(id), null);
    }
}
