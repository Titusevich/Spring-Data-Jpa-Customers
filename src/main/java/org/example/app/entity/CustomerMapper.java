package org.example.app.entity;

import org.example.app.dto.CustomerDtoRequest;
import org.springframework.stereotype.Component;

@Component
public class CustomerMapper {

    public Customer dtoCreateToEntity(CustomerDtoRequest request) {
        Customer customer = new Customer();

        Long id = request.id();
        if (id != null) customer.setId(id);

        String firstName = request.firstName();
        if (firstName != null) {
            if (!firstName.isBlank())
                customer.setFirstName(firstName);
        }

        String lastName = request.lastName();
        if (lastName != null) {
            if (!lastName.isBlank())
                customer.setLastName(lastName);
        }

        String location = request.location();
        if (lastName != null) {
            if (!location.isBlank())
                customer.setLocation(location);
        }

        String nickname = request.nickname();
        if (nickname != null) {
            if (!nickname.isBlank())
                customer.setNickname(nickname);
        }

        String phone = request.phone();
        if (phone != null) {
            if (!phone.isBlank())
                customer.setPhone(phone);
        }
        return customer;
    }

    public Customer dtoUpdateToEntity(Long id, CustomerDtoRequest request,
                                      Customer customerToUpdate) {
        if (id != null) customerToUpdate.setId(id);

        String firstName = request.firstName();
        if (firstName != null) {
            if (!firstName.isBlank())
                customerToUpdate.setFirstName(firstName);
        }

        String lastName = request.lastName();
        if (lastName != null) {
            if (!lastName.isBlank())
                customerToUpdate.setLastName(lastName);
        }

        String location = request.location();
        if (location != null) {
            if (!location.isBlank())
                customerToUpdate.setLocation(location);
        }

        String nickname = request.nickname();
        if (nickname != null) {
            if (!nickname.isBlank())
                customerToUpdate.setNickname(nickname);
        }

        String phone = request.phone();
        if (phone != null) {
            if (!phone.isBlank())
                customerToUpdate.setPhone(phone);
        }

        return customerToUpdate;
    }
}
