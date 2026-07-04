package com.fif.datalayer.dto;

import com.fasterxml.jackson.annotation.JsonProperty;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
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
    @NotBlank(message = "Fullname wajib di isi")
    @Size(min = 3, max = 100, message = "Fullname harus 3 sampai 100 karakter")
    private String fullName;

    @NotBlank(message = "NIK wajib diisi")
    @Pattern(regexp = "^[0-9]{16}$", message = "NIK harus 16 digit angka")
    @JsonProperty("identity_number")
    private String identityNumber;

    @JsonProperty("phone_number")
    @NotBlank(message = "Phone Number wajib di isi")
    @Size(min = 10, max = 15, message = "Phone number harus 10 sampai 15 karakter")
    @Pattern(regexp = "^[0-9]+$", message = "Phone number hanya boleh angka")
    private String phoneNumber;
}
