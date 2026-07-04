package com.fif.datalayer.service.creditapplication;

import java.util.List;

import com.fif.datalayer.dto.creditapplication.CreateCreditApplicationRequest;
import com.fif.datalayer.dto.creditapplication.CreditApplicationDashboardResponse;
import com.fif.datalayer.dto.creditapplication.CreditApplicationResponse;
import com.fif.datalayer.dto.creditapplication.CreditApplicationSummaryResponse;

public interface CreditApplicationService {

    CreditApplicationResponse createCreditApplication(CreateCreditApplicationRequest request);

    CreditApplicationResponse getCreditApplicationById(Long id);

    List<CreditApplicationResponse> getAllCreditApplication(String status);

    CreditApplicationSummaryResponse getCreditApplicationSummary(Long id);

    CreditApplicationDashboardResponse getDashboard(Long branchId);

}
