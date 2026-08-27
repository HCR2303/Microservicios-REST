package com.ebac.microservicios.client.dto.feign;

import com.ebac.microservicios.renderizado.client.dto.UserAccess;
import com.ebac.microservicios.renderizado.client.dto.feign.FeignApiAccessClient;
import com.ebac.microservicios.renderizado.client.dto.feign.FeignServiceAccess;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

class FeignServiceAccessTest {

    public static FeignServiceAccess accessService;

    @BeforeAll
    static void setUp() {
        AnnotationConfigApplicationContext context = new AnnotationConfigApplicationContext();
        context.scan("com.ebac.microservicios.renderizado.client.dto.feign");
        context.refresh();

        FeignApiAccessClient accessClient = (FeignApiAccessClient) context.getBean("accessClientFeign");
        accessService = new FeignServiceAccess(accessClient);
    }

    @Test
    void getUsAccessList() {
        accessService.getUsAccessList();
    }

    @Test
    void getUsAccessById() {
        accessService.getUsAccessById(1);
    }



    @Test
    void createUsAccess() {
        UserAccess newUser= UserAccess.builder()
                .username("root")
                .password("root")
                .build();
        accessService.createUsAccess(newUser);
    }

    @Test
    void updateUsAccess() {
        int idUpdate =1;
        UserAccess newUser= UserAccess.builder()
                .idAccess(idUpdate)
                .username("HCR333")
                .password("ajua0428")
                .build();
        accessService.updateUsAccess(newUser,idUpdate);
    }

    @Test
    void deleteUsAccess() {
        accessService.deleteUsAccess(1);
    }

    @Test
    void getUsAccessByName() {
        accessService.getUsAccessByName("HCR");
    }

    @Test
    void validUser() {
        accessService.validUser("HCR","ajua");
    }
}