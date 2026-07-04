package com.fif.datalayer.common.Exception;

import com.fif.datalayer.dto.CustomerResponse;
import com.fif.datalayer.entity.Customer;

public class Utils {

    public CustomerResponse toResponse(Customer customer) {
        return CustomerResponse.builder()
                .id(customer.getId())
                .fullName(customer.getFullName())
                .email(customer.getEmail())
                .phoneNumber(customer.getPhoneNumber())
                .build();

    }

}
