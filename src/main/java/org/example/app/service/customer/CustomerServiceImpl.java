package org.example.app.service.customer;

import org.example.app.dto.CustomerDtoRequest;
import org.example.app.entity.Customer;
import org.example.app.entity.CustomerMapper;
import org.example.app.repository.CustomerRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Collections;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.stream.StreamSupport;

@Service
@Qualifier("customerServiceImpl")
public class CustomerServiceImpl implements CustomerService {

    @Autowired
    private CustomerMapper mapper;

    @Autowired
    @Qualifier("customerRepository")
    private CustomerRepository repository;

    @Override
    @Transactional
    public Customer create(CustomerDtoRequest request) {
        Objects.requireNonNull(request,
                "Parameter [request] must not be null.");
        Customer customer = mapper.dtoCreateToEntity(request);
        return repository.save(customer);
    }

    @Override
    @Transactional
    public Optional<List<Customer>> getAll() {
        Iterable<Customer> iterable = repository.findAll();
        List<Customer> list =
                StreamSupport.stream(iterable.spliterator(), false)
                        .toList();
        return Optional.of(list);
    }

    @Override
    @Transactional
    public Customer getById(Long id) {
        Objects.requireNonNull(id,
                "Parameter [id] must not be null.");
        return repository.findById(id)
                .orElse(null);
    }

    @Override
    @Transactional
    public Customer updateById(Long id, CustomerDtoRequest request) {
        Objects.requireNonNull(request,
                "Parameter [request] must not be null.");
        if (id == null) {
            throw new IllegalArgumentException("Id must be provided!");
        }
        Optional<Customer> optional = repository.findById(id);
        if (optional.isPresent()) {
            Customer customerToUpdate = mapper.dtoUpdateToEntity(id, request,
                    optional.get());
            repository.save(customerToUpdate);
        }
        return repository.findById(id)
                .orElse(null);
    }

    @Override
    @Transactional
    public boolean deleteById(Long id) {
        Objects.requireNonNull(id,
                "Parameter [id] must not be null.");
        if (repository.findById(id).isPresent()) {
            repository.deleteById(id);
            return true;
        }
        return false;
    }

    @Override
    @Transactional
    public List<Customer> findByFirstName(String firstName) {
        return repository.findByFirstName(firstName)
                .orElse(Collections.emptyList());
    }

    @Override
    @Transactional
    public List<Customer> findByLastName(String lastName) {
        return repository.findByLastName(lastName)
                .orElse(Collections.emptyList());
    }

    @Override
    @Transactional
    public List<Customer> findByLocation(String location) {
        return repository.findByLocation(location)
                .orElse(Collections.emptyList());
    }

    @Override
    @Transactional
    public Customer findFirstByOrderByIdDesc() {
        return repository.findFirstByOrderByIdDesc()
                .orElse(null);
    }
}
