package com.fif.datalayer.dto.creditapplication;

import java.math.BigDecimal;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Data
public class DashboardGroupResponse {

    private String label;

    private Long applicationCount;

    private BigDecimal totalLoanAmount;
}
