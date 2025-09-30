package org.example.app.controller;

import org.example.app.dto.*;
import org.example.app.entity.Customer;
import org.example.app.service.customer.CustomerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Collections;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("api/v1/customers")
public class CustomerController {

    private final CustomerService service;

    @Autowired
    public CustomerController(@Qualifier("customerServiceImpl") CustomerService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<CustomerDtoCreateResponse> createCustomer(
            @RequestBody CustomerDtoRequest request) {
        Customer customer = service.create(request);
        return customer != null ?
                ResponseEntity.status(HttpStatus.OK)
                        .body(CustomerDtoCreateResponse.of(true, customer)) :
                ResponseEntity.status(HttpStatus.OK)
                        .body(CustomerDtoCreateResponse.of(false, null));
    }

    @GetMapping
    public ResponseEntity<CustomerDtoGetListResponse> getAllCustomers() {
        Optional<List<Customer>> optional = service.getAll();
        if (optional.isPresent()) {
            List<Customer> list = optional.get();
            return !list.isEmpty() ?
                    ResponseEntity.status(HttpStatus.OK)
                            .body(CustomerDtoGetListResponse.of(
                                    false, list)) :
                    ResponseEntity.status(HttpStatus.OK)
                            .body(CustomerDtoGetListResponse.of(
                                    true, Collections.emptyList()));
        } else {
            return ResponseEntity.status(HttpStatus.OK)
                    .body(CustomerDtoGetListResponse.of(
                            true, Collections.emptyList()));
        }
    }

    @GetMapping("/{id}")
    public ResponseEntity<CustomerDtoGetByIdResponse> getCustomerById(
            @PathVariable("id") Long id) {
        Customer customer = service.getById(id);
        return customer != null ?
                ResponseEntity.status(HttpStatus.OK)
                        .body(CustomerDtoGetByIdResponse.of(
                                id, true, customer)) :
                ResponseEntity.status(HttpStatus.OK)
                        .body(CustomerDtoGetByIdResponse.of(
                                id, false, null));
    }

    @PutMapping("/{id}")
    public ResponseEntity<CustomerDtoUpdateResponse> updateCustomerById(
            @PathVariable("id") Long id,
            @RequestBody CustomerDtoRequest request) {
        Customer customer = service.getById(id);
        return customer != null ?
                ResponseEntity.status(HttpStatus.OK)
                        .body(CustomerDtoUpdateResponse.of(id, true,
                                service.updateById(id, request))) :
                ResponseEntity.status(HttpStatus.OK)
                        .body(CustomerDtoUpdateResponse.of(id, false,
                                null));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<CustomerDtoDeleteResponse> deleteCustomerById(
            @PathVariable("id") Long id) {
        return service.deleteById(id) ?
                ResponseEntity.status(HttpStatus.OK)
                        .body(CustomerDtoDeleteResponse.of(id, true)) :
                ResponseEntity.status(HttpStatus.OK)
                        .body(CustomerDtoDeleteResponse.of(id, false));
    }

    @GetMapping("/first-name/{firstName}")
    public ResponseEntity<CustomerDtoGetListResponse> getByFirstName(
            @PathVariable(value = "firstName") String firstName) {
        List<Customer> list = service.findByFirstName(firstName);
        if (!list.isEmpty()) {
            return ResponseEntity.status(HttpStatus.OK)
                    .body(CustomerDtoGetListResponse.of(false,
                            list));
        } else
            return ResponseEntity.status(HttpStatus.OK)
                    .body(CustomerDtoGetListResponse.of(true,
                            Collections.emptyList()));
    }

    @GetMapping("/last-name/{lastName}")
    public ResponseEntity<CustomerDtoGetListResponse> getByLastName(
            @PathVariable(value = "lastName") String lastName) {
        List<Customer> list = service.findByLastName(lastName);
        if (!list.isEmpty()) {
            return ResponseEntity.status(HttpStatus.OK)
                    .body(CustomerDtoGetListResponse.of(false,
                            list));
        } else
            return ResponseEntity.status(HttpStatus.OK)
                    .body(CustomerDtoGetListResponse.of(true,
                            Collections.emptyList()));
    }

    @GetMapping("/find-by-location/{location}")
    public ResponseEntity<CustomerDtoGetListResponse> getByLocation(
            @PathVariable(value = "location") String location) {
        List<Customer> list = service.findByLocation(location);
        if (!list.isEmpty()) {
            return ResponseEntity.status(HttpStatus.OK)
                    .body(CustomerDtoGetListResponse.of(false,
                            list));
        } else
            return ResponseEntity.status(HttpStatus.OK)
                    .body(CustomerDtoGetListResponse.of(true,
                            Collections.emptyList()));
    }

    @GetMapping("/last-entity")
    public ResponseEntity<CustomerDtoGetLastEntityResponse> getLastEntity() {
        Customer customer = service.findFirstByOrderByIdDesc();
        return customer != null ?
                ResponseEntity.status(HttpStatus.OK)
                        .body(CustomerDtoGetLastEntityResponse.of(true, customer))
                :
                ResponseEntity.status(HttpStatus.OK)
                        .body(CustomerDtoGetLastEntityResponse.of(false, null));
    }
}
