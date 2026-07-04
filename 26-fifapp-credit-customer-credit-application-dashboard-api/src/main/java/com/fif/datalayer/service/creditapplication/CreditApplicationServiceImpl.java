package com.fif.datalayer.service.creditapplication;

import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.List;

import org.springframework.stereotype.Service;

import com.fif.datalayer.common.Exception.CustomerNotFoundException;
import com.fif.datalayer.common.Exception.VehicleNotFoundException;
import com.fif.datalayer.dao.CreditApplicationRepository;
import com.fif.datalayer.dao.CustomerRepository;
import com.fif.datalayer.dao.VehicleRepository;
import com.fif.datalayer.dto.creditapplication.CreateCreditApplicationRequest;
import com.fif.datalayer.dto.creditapplication.CreditApplicationDashboardResponse;
import com.fif.datalayer.dto.creditapplication.CreditApplicationResponse;
import com.fif.datalayer.dto.creditapplication.CreditApplicationSummaryResponse;
import com.fif.datalayer.dto.creditapplication.DashboardGroupResponse;
import com.fif.datalayer.entity.CreditApplication;
import com.fif.datalayer.entity.Customer;
import com.fif.datalayer.entity.Vehicle;

import io.micrometer.observation.annotation.ObservationKeyValue;

@Service
public class CreditApplicationServiceImpl implements CreditApplicationService {

        private static final String SUBMITTED_STATUS = "SUBMITTED";
        private static final Long DEFAULT_BRANCH_ID = 10L;

        private final CreditApplicationRepository creditApplicationRepository;

        private final CustomerRepository customerRepository;

        private final VehicleRepository vehicleRepository;

        public CreditApplicationServiceImpl(CreditApplicationRepository creditApplicationRepository,
                        CustomerRepository customerRepository,
                        VehicleRepository vehicleRepository) {
                this.creditApplicationRepository = creditApplicationRepository;
                this.customerRepository = customerRepository;
                this.vehicleRepository = vehicleRepository;
        }

        @Override
        public CreditApplicationResponse createCreditApplication(CreateCreditApplicationRequest request) {
                Customer customer = customerRepository.findById(request.getCustomerId())
                                .orElseThrow(() -> new CustomerNotFoundException(request.getCustomerId()));
                Vehicle vehicle = vehicleRepository.findById(request.getVehicleId())
                                .orElseThrow(() -> new VehicleNotFoundException(request.getVehicleId()));

                CreditApplication creditApplication = CreditApplication.builder()
                                .customer(customer)
                                .vehicle(vehicle)
                                .branchId(getBranchIdOrDefault(request.getBranchID()))
                                .loanAmount(request.getLoanAmount())
                                .tenorMonth(request.getTenorMonth())
                                .status(SUBMITTED_STATUS)
                                .build();

                CreditApplication savedCreditApplication = creditApplicationRepository.save(creditApplication);

                return toResponse(savedCreditApplication);
        }

        @Override
        public CreditApplicationResponse getCreditApplicationById(Long id) {
                return creditApplicationRepository.findById(id)
                                .map(this::toResponse)
                                .orElse(null);
        }

        @Override
        public List<CreditApplicationResponse> getAllCreditApplication(String status) {
                List<CreditApplication> creditApplications;

                if (status == null || status.isBlank()) {
                        creditApplications = creditApplicationRepository.findAllWithCustomerAndVehicle();
                } else {
                        creditApplications = creditApplicationRepository.findByStatusWithCustomerAndVehicle(status);
                }

                return creditApplications.stream().map(this::toResponse).toList();
        }

        @Override
        public CreditApplicationSummaryResponse getCreditApplicationSummary(Long id) {
                return creditApplicationRepository.findById(id)
                                .map(this::toSummaryResponse)
                                .orElse(null);
        }

        @Override
        public CreditApplicationDashboardResponse getDashboard(Long branchId) {
                Object[] summary = unwrapSingleRow(creditApplicationRepository.calculateDashboardSummary(branchId));

                return new CreditApplicationDashboardResponse(
                                branchId,
                                toLong(summary[0]),
                                toBigDecimal(summary[1]),
                                toBigDecimal(summary[2]),
                                toBigDecimal(summary[3]),
                                toBigDecimal(summary[4]),
                                toDashboardGroups(creditApplicationRepository.calculateDashboardByStatus(branchId)),
                                toDashboardGroups(creditApplicationRepository.calculateDashboardByTenorMonth(branchId)),
                                toDashboardGroups(creditApplicationRepository
                                                .calculateDashboardByVehicleBrand(branchId)));
        }

        private CreditApplicationSummaryResponse toSummaryResponse(CreditApplication creditApplication) {
                Customer customer = creditApplication.getCustomer();
                Vehicle vehicle = creditApplication.getVehicle();
                String vehicleName = vehicle.getBrand() + " " + vehicle.getModel();

                return new CreditApplicationSummaryResponse(
                                creditApplication.getId(),
                                creditApplication.getStatus(),
                                creditApplication.getBranchId(),
                                customer.getFullName(),
                                customer.getPhoneNumber(),
                                vehicleName,
                                vehicle.getPlateNumber(),
                                creditApplication.getLoanAmount(),
                                creditApplication.getTenorMonth());
        }

        private CreditApplicationResponse toResponse(CreditApplication creditApplication) {
                Customer customer = creditApplication.getCustomer();
                Vehicle vehicle = creditApplication.getVehicle();

                return new CreditApplicationResponse(
                                creditApplication.getId(),
                                customer.getId(),
                                customer.getFullName(),
                                vehicle.getId(),
                                creditApplication.getBranchId(),
                                vehicle.getPlateNumber(),
                                creditApplication.getLoanAmount(),
                                creditApplication.getTenorMonth(),
                                creditApplication.getStatus());
        }

        private Long getBranchIdOrDefault(Long branchId) {
                if (branchId == null) {
                        return DEFAULT_BRANCH_ID;
                }

                return branchId;
        }

        private List<DashboardGroupResponse> toDashboardGroups(List<Object[]> rows) {
                return rows.stream()
                                .map(row -> new DashboardGroupResponse(
                                                String.valueOf(row[0]),
                                                toLong(row[1]),
                                                toBigDecimal(row[2])))
                                .toList();
        }

        private Object[] unwrapSingleRow(Object result) {
                if (result instanceof Object[] row && row.length == 1 && row[0] instanceof Object[] nestedRow) {
                        return nestedRow;
                }

                return (Object[]) result;
        }

        private Long toLong(Object value) {
                if (value instanceof BigInteger bigInteger) {
                        return bigInteger.longValue();
                }

                if (value instanceof Number number) {
                        return number.longValue();
                }

                return Long.valueOf(String.valueOf(value));
        }

        private BigDecimal toBigDecimal(Object value) {
                if (value instanceof BigDecimal bigDecimal) {
                        return bigDecimal;
                }

                if (value instanceof BigInteger bigInteger) {
                        return new BigDecimal(bigInteger);
                }

                if (value instanceof Number number) {
                        return BigDecimal.valueOf(number.doubleValue());
                }

                return new BigDecimal(String.valueOf(value));
        }
}
