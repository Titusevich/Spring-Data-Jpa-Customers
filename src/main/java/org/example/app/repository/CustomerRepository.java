package org.example.app.repository;

import org.example.app.entity.Customer;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Qualifier("customerRepository")
@Repository
public interface CustomerRepository extends JpaRepository<Customer, Long> {

    Optional<List<Customer>> findByFirstName(String firstName);
    Optional<List<Customer>> findByLastName(String lastName);
    Optional<List<Customer>> findByLocation(String location);
    Optional<Customer> findFirstByOrderByIdDesc();
}
