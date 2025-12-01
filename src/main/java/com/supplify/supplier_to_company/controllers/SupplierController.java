package com.supplify.supplier_to_company.controllers;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.supplify.supplier_to_company.dtos.SupplierRegistrationDto;
import com.supplify.supplier_to_company.models.Supplier;
import com.supplify.supplier_to_company.services.SupplierService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/s2c/api/v1/supplier")
public class SupplierController {

    @Autowired
    private ObjectMapper objectMapper;
    @Autowired
    SupplierService supplierService;

    @PostMapping("/startregistration")
    public ResponseEntity startRegistration(
            // MultipartFile will be used to store the pdfs uploaded by supplier
            // on ImageKit and ImageKit will return a url to Spring which will be stored
            // the database
            @RequestPart(value = "gstCertificate")MultipartFile gstCertificate,
            @RequestPart(value = "panCard")MultipartFile panCard,
            @RequestPart(value = "businessLicense")MultipartFile businessLicense,
            @RequestPart(value = "isoCertificate")MultipartFile isoCertificate,
            @RequestPart(value = "msmeCertificate")MultipartFile msmeCertificate,
            @RequestPart(value = "insurancePapers")MultipartFile insurancePapers,

            @RequestPart(value = "supplierInformation") String supplierInfo
    ) throws JsonProcessingException {
        //The String supplierInfo is storing the suppliers information (in JSON format) as a string
        // (name,etc.) which will be mapped as a SupplierRegistrationDto by the object of ObjectMapper class -objectMapper
        // which uses the .readValue() method.
        // The objectMapper reads the string and maps it to the DTO accordingly for saving it in
        // the database
        try{
            SupplierRegistrationDto supplierRegistrationDto = objectMapper.readValue(supplierInfo,SupplierRegistrationDto.class);
                Supplier supplier = supplierService.registerSupplier(
                         gstCertificate,
                         panCard,
                         businessLicense,
                         isoCertificate,
                         msmeCertificate,
                         insurancePapers,
                        supplierRegistrationDto
                );

                Map<String,Object> responseBody= new HashMap<>();
                responseBody.put("message", "Supplier registration started successfully");
                responseBody.put("referencID",supplier.getReferenceID());

                return ResponseEntity.ok(responseBody);
            }catch (JsonProcessingException e){
                Map<String, Object> errorResponse= new HashMap<>();
                errorResponse.put("error","Invalid supplier information format");
                errorResponse.put("message",e.getMessage());
                return ResponseEntity.badRequest().body(errorResponse);
            }catch (RuntimeException e){
                Map<String, Object> errorResponse= new HashMap<>();
                errorResponse.put("error","Failed to process supplier registraion");
                errorResponse.put("message",e.getMessage());
                return ResponseEntity.badRequest().body(errorResponse);
        }


    }

}

