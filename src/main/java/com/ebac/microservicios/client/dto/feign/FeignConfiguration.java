package com.ebac.microservicios.client.dto.feign;


import com.fasterxml.jackson.databind.ObjectMapper; //Importante distingir esta importación por el método en el constructor
import feign.Feign;
import feign.jackson.JacksonDecoder;
import feign.jackson.JacksonEncoder;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.PropertySource;

@Configuration
@PropertySource("classpath:application-dev.properties")
public class FeignConfiguration {

    @Value("${api.url.usuarios}")
    private String urlUsers;

    @Value("${api.url.telefonos}")
    private String urlPhones;

    private final ObjectMapper mapper;

    public FeignConfiguration() {
        mapper = new ObjectMapper();
        mapper.findAndRegisterModules();
    }

    @Bean(name="userClientFeign")
    FeignApiUserClient getUserClient(){
        return Feign.builder()
                .encoder(new JacksonEncoder())
                .decoder(new JacksonDecoder())
                .target(FeignApiUserClient.class,urlUsers);
    }

    @Bean(name="phoneClientFeign")
    FeignApiPhoneClient getPhoneClient(){
        return Feign.builder()
                .encoder(new JacksonEncoder())
                .decoder(new JacksonDecoder())
                .target(FeignApiPhoneClient.class,urlPhones);
    }
}
