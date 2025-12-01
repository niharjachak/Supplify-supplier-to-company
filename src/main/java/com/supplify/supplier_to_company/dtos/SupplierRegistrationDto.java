package com.supplify.supplier_to_company.dtos;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;


@Data
@NoArgsConstructor
@AllArgsConstructor
public class SupplierRegistrationDto {

    private String supplierName;
    private String gstNumber;
    private String panNumber;
    private String address;
    private String contactPersonName;
    private String contactEmail;
    private String contactPhone;
    private String country;
    private String industryCategory;
    private String businessType;
    private Integer yearOfEstablishment;
    private Integer numberOfEmployees;

    //Banking
    private String bankAccountNumber;
    private String ifscOrSwift;
    private String bankName;
    private String branchAddress;

    //AdditionalInformation
    private String shippingCapabilities;
    private String paymentTerms;
    private String annualRevenueRange;
}
