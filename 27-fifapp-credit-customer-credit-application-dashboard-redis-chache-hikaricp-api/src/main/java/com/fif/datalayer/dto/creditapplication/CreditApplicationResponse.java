package com.fif.datalayer.dto.creditapplication;

import java.math.BigDecimal;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class CreditApplicationResponse {

    private Long id;

    private Long customerId;

    private String customerName;

    private Long vehicleId;

    private Long branchID;

    private String plateNumber;

    private BigDecimal loanAmount;

    private Integer tenorMonth;

    private String status;

}
