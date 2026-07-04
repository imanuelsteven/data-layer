package com.fif.datalayer.dto.customer;

import com.fasterxml.jackson.annotation.JsonProperty;

import jakarta.validation.constraints.NotBlank;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class CreateCustomerRequest {
    @NotBlank
    @JsonProperty("full_name")
    private String fullName;
    @JsonProperty("phone_number")
    @NotBlank
    private String phoneNumber;
    @JsonProperty("email")
    @NotBlank
    private String email;
}
