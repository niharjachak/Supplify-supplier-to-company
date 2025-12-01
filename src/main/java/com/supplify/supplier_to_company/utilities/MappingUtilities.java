package com.supplify.supplier_to_company.utilities;

import com.supplify.supplier_to_company.dtos.SupplierRegistrationDto;
import com.supplify.supplier_to_company.models.Supplier;
import org.springframework.stereotype.Component;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Random;

@Component
public class MappingUtilities {


    // This method takes a SupplierRegistrationDto as input and maps it ti corresponding
    //Supplier model
    public Supplier mapSupplierDtoToSupplier(SupplierRegistrationDto dto){


            Supplier supplier = new Supplier();

            supplier.setSupplierName(dto.getSupplierName());
            supplier.setGstNumber(dto.getGstNumber());
            supplier.setPanNumber(dto.getPanNumber());
            supplier.setAddress(dto.getAddress());
            supplier.setContactPersonName(dto.getContactPersonName()); // spelling mismatch
            supplier.setContactEmail(dto.getContactEmail());
            supplier.setContactPhone(dto.getContactPhone());
            supplier.setCountry(dto.getCountry());
            supplier.setIndustryCategory(dto.getIndustryCategory());
            supplier.setBusinessType(dto.getBusinessType());
            supplier.setYearOfEstablishment(dto.getYearOfEstablishment());
            supplier.setNumberOfEmployees(dto.getNumberOfEmployees());

            // Banking
            supplier.setBankAccountNumber(dto.getBankAccountNumber());
            supplier.setIfscOrSwift(dto.getIfscOrSwift());
            supplier.setBankName(dto.getBankName());
            supplier.setBranchAddress(dto.getBranchAddress());

            // Additional Information
            supplier.setShippingCapabilities(dto.getShippingCapabilities());
            supplier.setPaymentTerms(dto.getPaymentTerms());
            supplier.setAnnualRevenueRange(dto.getAnnualRevenueRange());

            // System-set values
            supplier.setStatus("PENDING_APPROVAL");
            supplier.setReviewStatus("NOT_REVIEWED");
            supplier.setIsActive(true);
            supplier.setReferenceID(generateReferenceId());
            supplier.setCreatedAt(LocalDateTime.now());
            supplier.setUpdatedAt(LocalDateTime.now());

            return supplier;
        }

    private String generateReferenceId() {
        String pref = "SUP-" + LocalDate.now().format(DateTimeFormatter.ofPattern("yyyyMM"));
        String randomPart= String.format("%04d", new Random().nextInt(10000));

        return pref +"-"+randomPart;

    }


}

