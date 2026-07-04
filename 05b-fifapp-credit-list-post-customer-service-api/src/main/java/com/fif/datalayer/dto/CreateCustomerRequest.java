package com.fif.datalayer.dto;

import com.fasterxml.jackson.annotation.JsonProperty;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class CreateCustomerRequest {
    @JsonProperty("full_name")
    private String fullName;
    @JsonProperty("identity_number")
    private String identityNumber;
    @JsonProperty("phone_number")
    private String phoneNumber;
}
