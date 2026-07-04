package com.fif.datalayer.database;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Data
@Builder
public class DatabaseCustomerRow {

    private Long id;
    private String fullName;
    private String phoneNumber;
    private String email;

}
