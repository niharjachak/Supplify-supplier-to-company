package com.supplify.supplier_to_company.services;

import com.supplify.supplier_to_company.exceptions.UploadFileException;
import io.imagekit.sdk.ImageKit;
import io.imagekit.sdk.models.FileCreateRequest;
import io.imagekit.sdk.models.results.Result;
import lombok.extern.slf4j.Slf4j;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.Base64;

@Slf4j
@Service
public class ImageKitService {

    @Autowired
    private  ImageKit imageKit;
    // This method will try to upload a particular file for 3 times if it fails to upload
    // and return a result
    public Result uploadFile(MultipartFile file, String fileName, String folder) {
        int maxRetries=3;
        int retryCount=0;

        //Validating the file
        if(file== null || file.isEmpty()){
            throw new UploadFileException( "File is Empty or null"+ fileName);
        }
        try {

            long fileSizeInMB= file.getSize()/1024*1024;
            log.info("Attempting to upload file: {} (size: {} MB) to folder: {}",fileName,fileSizeInMB,folder);

            // verifying file size below 25 mb
            if(file.getSize() > 25* 1024*1024){   //25MB limit
                throw new UploadFileException("File size exceeds 25MB limit : "+fileName);

            }
        }catch (Exception e){
            log.warn("Could not determine fileSize for: {}",fileName);
        }

        while(retryCount < maxRetries){

            try {

                // Converting the file into bytes
                // USing the Base64 library we encrypt the byte file to Base64 format
                //for prevention of any hacking
                byte [] fileBytes= file.getBytes();
                log.debug("file size: {}, attempts {}/{}",fileBytes.length,retryCount+1,maxRetries);
                // encoding the fileBytes to Base64 to prevent hacking during network transit
                String base64 = Base64.getEncoder().encodeToString((fileBytes) );

                // Uploading the file to ImageKit
                FileCreateRequest fileCreateRequest = new FileCreateRequest(
                        base64,
                        fileName
                );

                //creating a  folder in imagekit
                fileCreateRequest.setFolder(folder);
                // every file will have unique fileName
                fileCreateRequest.setUseUniqueFileName(true);

                // uploading the file to imagekit
                Result result= imageKit.upload(fileCreateRequest);
                log.info("Successfully uploaded file: {} with URL: {}",fileName,result.getUrl());
                return result;

            }catch (IOException e){

                log.error("Error uploading file in ImageKit: {}", e.getMessage());
                throw new UploadFileException((e.getMessage()));
            } catch (Exception e) {
                retryCount++;

                if(retryCount <maxRetries){
                    long waitTime= retryCount* 1000L;
                    log.warn("Upload failed for '{}' on attempt {}/{} . Retrying in {} ms. Error: {}"
                    ,fileName,retryCount,maxRetries,waitTime,e.getMessage());

                    try {
                        Thread.sleep(waitTime);
                    }catch (InterruptedException ie){
                        Thread.currentThread().interrupt();
                        throw new UploadFileException("Upload Interrupted for file: "+fileName);
                    }
                }
                else{
                    log.error("Failed to Upload file '{}' after {} attempts. Excecution type: {}",
                            fileName, maxRetries , e.getClass().getName(), e
                    );
                }
            }


        }
        throw new UploadFileException("Failed to upload file to ImageKit after "+maxRetries+" attempts: "+fileName);


    }
}
