package com.supplify.supplier_to_company.config;

import io.imagekit.sdk.ImageKit;
import io.imagekit.sdk.config.Configuration;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;

@org.springframework.context.annotation.Configuration
public class ImageKitConfig {

    // These are required to create an ImageKit object so we can store the documents of supplier
    // in the imagekit folder and the urls sent by ImageKit in the database
    // These values are imported from the application properties file
    // @VALUE is used to read values of properties defined in application.properties
    @Value("${image.kit.public.key}")
     private String publicKey;

    @Value("${image.kit.private.key}")
     private String privateKey;

    @Value("${image.kit.url}")
     private String url;

    // Creating the ImageKit object as Bean so it can be Autowired ANYWHERE.
    // When the project in run it will create an ImageKit object and keep it ready in IOC
    // for using wherever required
    @Bean
    public ImageKit imageKit(){
        ImageKit imageKit= ImageKit.getInstance();

        Configuration configuration = new Configuration(
                publicKey,
                privateKey,
                url
        );
        imageKit.setConfig(configuration);
        return imageKit;

    }

}
