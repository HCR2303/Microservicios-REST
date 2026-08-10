package com.ebac.microservicios.client.dto.restTemplate;

import com.ebac.microservicios.client.dto.Usuario;
import com.ebac.microservicios.dataBase.MicroserviciosApplication;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.client.RestTemplate;
import tools.jackson.databind.ObjectMapper;

class RestTamplateServiceTest {

    private RestTamplateService restTamplateService;


    @BeforeEach
    public void startTest(){
        RestTemplate restTemplate=new RestTemplate();
        RestTemplateClient restTemplateClient=new RestTemplateClient(restTemplate);
        ObjectMapper objectMapper=new ObjectMapper();
        this.restTamplateService=new RestTamplateService(restTemplateClient,objectMapper);

    }

    @Test
    void getUsersTest() {
        restTamplateService.getUsers();
    }

    @Test
    void getUserByIdTest() {
        restTamplateService.getUserById(1);
    }

    @Test
    void createUserTest() {
        Usuario newUser= Usuario.builder()
                .name("Pancracio2")
                .age(12)
                .build();

        restTamplateService.createUser(newUser);
    }

    @Test
    void updateUserTest() {
        Usuario newUser= Usuario.builder()
                .idUser(2)
                .name("Rupert")
                .age(35)
                .build();

        restTamplateService.updateUser(newUser,2);
    }

    @Test
    void deleteUserTest() {
        restTamplateService.deleteUser(6);
    }
}