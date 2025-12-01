package com.supplify.supplier_to_company.services;

import com.supplify.supplier_to_company.exceptions.UploadFileException;
import com.supplify.supplier_to_company.models.Supplier;
import com.supplify.supplier_to_company.models.SupplierDocument;
import com.supplify.supplier_to_company.repository.SupplierDocumentRepository;
import io.imagekit.sdk.models.results.Result;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.time.LocalDateTime;

@Slf4j
@Service
public class DocumentService {

    @Autowired
    ImageKitService imageKitService;

    @Autowired
    SupplierDocumentRepository supplierDocumentRepository;


    // This method calls the ImageKitService to upload the documentFiles and after uploading the files we create a SupplierDocument
    // in the SupplierDocument we set the fileUrl of the file stored in ImageKit
    public SupplierDocument uploadSupplierDocuments(Supplier supplier, String fileType, MultipartFile file ) {

        try {
            log.info("Uploading  {} document for supplierId: {}",fileType,supplier.getId());
            // a folder will be created to store the supplier documents
            // it will be named after the supplier id
            String folder= "/suppliers/"+supplier.getId().toString();
            String fileName= file.getOriginalFilename();

            // After uploading the files to ImageKit, it returns a result Url
            // This url is set into the pg-database by the SupplierDocumentRepository

            Result result= imageKitService.uploadFile(file,fileName, folder);

            SupplierDocument supplierDocument= new SupplierDocument();
            supplierDocument.setSupplier(supplier);
            supplierDocument.setDocumentType(fileType);
            supplierDocument.setUploadedAt(LocalDateTime.now());
            supplierDocument.setCreatedAt(LocalDateTime.now());
            supplierDocument.setUpdatedAt(LocalDateTime.now());
            //supplierDocument.setExpiryDate(LocalDate.now());
            supplierDocument.setStatus("ACTIVE");

            supplierDocument.setFileurl(result.getUrl());

            SupplierDocument saved=  supplierDocumentRepository.save(supplierDocument);
            log.info("Successfully saved {} document for supplierId: {}",fileType,supplier.getId());
            return saved;

        }
        catch (UploadFileException e){
            log.error(e.getMessage());
            throw new RuntimeException( e.getMessage());
        }


    }
}
