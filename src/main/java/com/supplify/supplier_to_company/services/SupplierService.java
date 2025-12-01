package com.supplify.supplier_to_company.services;

import com.supplify.supplier_to_company.dtos.SupplierRegistrationDto;
import com.supplify.supplier_to_company.exceptions.UploadFileException;
import com.supplify.supplier_to_company.models.Supplier;
import com.supplify.supplier_to_company.models.SupplierDocument;
import com.supplify.supplier_to_company.repository.SupplierRepository;
import com.supplify.supplier_to_company.utilities.MappingUtilities;
import io.imagekit.sdk.models.results.Result;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;



@Service
public class SupplierService {

    @Autowired
    DocumentService documentService;

    @Autowired
    MappingUtilities mappingUtilities;

    @Autowired
    SupplierRepository supplierRepository;

    public Supplier registerSupplier(
            MultipartFile gstCertificate,
            MultipartFile panCard,
            MultipartFile businessLicense,
            MultipartFile isoCertificate,
            MultipartFile msmeCertificate,
            MultipartFile insurancePapers,
            SupplierRegistrationDto supplierRegistrationDto
    ) {
        // We need to map SupplierDto to Supplier Object
        Supplier supplier =mappingUtilities.mapSupplierDtoToSupplier(supplierRegistrationDto);
        supplier= saveSupplier(supplier);


        documentService.uploadSupplierDocuments(
                supplier,
                "gstCertificate",
                gstCertificate

        );

        documentService.uploadSupplierDocuments(
                supplier,
                "panCard",
                panCard

        );

        documentService.uploadSupplierDocuments(
                supplier,
                "businessLicense",
                businessLicense

        );

        documentService.uploadSupplierDocuments(
                supplier,
                "isoCertificate",
                isoCertificate

        );

        documentService.uploadSupplierDocuments(
                supplier,
                "msmeCertificate",
                msmeCertificate

        );

        documentService.uploadSupplierDocuments(
                supplier,
                "insurancePapers",
                insurancePapers

        );

        return supplier;
    }
    public  Supplier saveSupplier (Supplier supplier){
        return supplierRepository.save(supplier);
    }
}
