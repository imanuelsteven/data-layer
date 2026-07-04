package com.fif.datalayer.rest;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import com.fif.datalayer.common.Exception.CustomerNotFoundException;
import com.fif.datalayer.dto.creditapplication.CreateCreditApplicationRequest;
import com.fif.datalayer.dto.creditapplication.CreditApplicationDashboardResponse;
import com.fif.datalayer.dto.creditapplication.CreditApplicationResponse;
import com.fif.datalayer.dto.creditapplication.CreditApplicationSummaryResponse;
import com.fif.datalayer.service.creditapplication.CreditApplicationService;

import lombok.RequiredArgsConstructor;

@RequestMapping("api/credit-applications")
@RestController
@RequiredArgsConstructor
public class CreditApplicationController {

    private final CreditApplicationService creditApplicationService;

    @GetMapping("{creditApplicationId}")
    public CreditApplicationResponse getCreditApplication(@PathVariable Long creditApplicationId) {
        CreditApplicationResponse creditApplication = creditApplicationService.getCreditApplicationById(
                creditApplicationId);

        if (creditApplication == null) {
            throw new CustomerNotFoundException(creditApplicationId);
        }

        return creditApplication;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public CreditApplicationResponse addCreditApplication(@RequestBody CreateCreditApplicationRequest request) {
        return creditApplicationService.createCreditApplication(request);
    }

    @GetMapping
    public List<CreditApplicationResponse> getAllCreditApplication(@RequestParam(required = false) String status) {
        return creditApplicationService.getAllCreditApplication(status);
    }

    @GetMapping("/n-plus-one")
    public List<CreditApplicationResponse> getAllCreditApplicationForNPlusOne() {
        return creditApplicationService.getAllCreditApplication(null);
    }

    @GetMapping("{creditApplicationId}/summary")
    public CreditApplicationSummaryResponse getCreditApplicationSummary(
            @PathVariable Long creditApplicationId) {
        CreditApplicationSummaryResponse summary = creditApplicationService.getCreditApplicationSummary(
                creditApplicationId);

        if (summary == null) {
            throw new CustomerNotFoundException(creditApplicationId);
        }

        return summary;
    }

    @GetMapping("/dashboard")
    public CreditApplicationDashboardResponse getDashboard(@RequestParam Long branchId) {
        return creditApplicationService.getDashboard(branchId);
    }

}
