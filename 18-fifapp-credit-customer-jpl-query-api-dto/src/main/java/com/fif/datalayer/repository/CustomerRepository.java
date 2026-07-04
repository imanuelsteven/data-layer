// package com.fif.datalayer.repository;

// import java.util.ArrayList;
// import java.util.List;
// import java.util.Optional;

// import org.springframework.stereotype.Repository;

// import com.fif.datalayer.dto.CreateCustomerRequest;
// import com.fif.datalayer.entity.Customer;

// public class CustomerRepository {
//         public List<Customer> customerStorage = new ArrayList<>(List.of(
//                         Customer.builder()
//                                         .id(1L)
//                                         .fullName("Steven")
//                                         .identityNumber("3320071908040001")
//                                         .phoneNumber("085876904333")
//                                         .build(),
//                         Customer.builder()
//                                         .id(2L)
//                                         .fullName("Andy")
//                                         .identityNumber("3320071908040002")
//                                         .phoneNumber("085876904111")
//                                         .build(),
//                         Customer.builder()
//                                         .id(3L)
//                                         .fullName("Risjad")
//                                         .identityNumber("3320071908040003")
//                                         .phoneNumber("085876904222")
//                                         .build()));

//         public List<Customer> findAll() {
//                 return customerStorage;
//         }

//         public Optional<Customer> findById(Long id) {
//                 return customerStorage.stream()
//                                 .filter(user -> id.equals(user.getId()))
//                                 .findFirst();
//         }

//         public Customer save(CreateCustomerRequest request) {
//                 // ini buat cek id terakhir dan di store
//                 long nextId = customerStorage.stream()
//                                 .mapToLong(Customer::getId)
//                                 .max()
//                                 .orElse(0L) + 1;
//                 // buat customer baru
//                 Customer savedCustomer = Customer.builder()
//                                 .id(nextId)
//                                 .fullName(request.getFullName())
//                                 .identityNumber(request.getIdentityNumber())
//                                 .phoneNumber(request.getPhoneNumber())
//                                 .build();

//                 // save to list storage
//                 customerStorage.add(savedCustomer);
//                 return savedCustomer;
//         }

// }
