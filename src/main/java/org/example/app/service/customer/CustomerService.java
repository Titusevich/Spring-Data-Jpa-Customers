package org.example.app.service.customer;

import org.example.app.dto.CustomerDtoRequest;
import org.example.app.entity.Customer;
import org.example.app.service.BaseService;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public interface CustomerService extends BaseService<Customer, CustomerDtoRequest> {
    Customer create(CustomerDtoRequest request);
    Optional<List<Customer>> getAll();
    Customer getById(Long id);
    Customer updateById(Long id, CustomerDtoRequest request);
    boolean deleteById(Long id);
    List<Customer> findByFirstName(String firstName);
    List<Customer> findByLastName(String lastName);
    List<Customer> findByLocation(String location);
    Customer findFirstByOrderByIdDesc();
}
