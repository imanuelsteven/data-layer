package com.fif.datalayer.service.creditapplication;

import com.fif.datalayer.dto.creditapplication.CreateCreditApplicationRequest;
import com.fif.datalayer.dto.creditapplication.CreditApplicationResponse;

public interface CreditApplicationService {

    CreditApplicationResponse createCreditApplication(CreateCreditApplicationRequest request);

    CreditApplicationResponse getCreditApplicationById(Long id);

}
