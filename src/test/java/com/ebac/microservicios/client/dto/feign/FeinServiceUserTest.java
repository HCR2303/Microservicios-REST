package com.ebac.microservicios.client.dto.feign;

import com.ebac.microservicios.client.dto.Usuario;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import static org.junit.jupiter.api.Assertions.*;

class FeinServiceUserTest {

    public static FeinServiceUser feinServiceUser;

    @BeforeAll
    static void setUp(){
        AnnotationConfigApplicationContext context=new AnnotationConfigApplicationContext();
        context.scan("com.ebac.microservicios.client.dto.feign");
        context.refresh();

        FeignApiUserClient userClient= (FeignApiUserClient) context.getBean("userClientFeign");
        feinServiceUser=new FeinServiceUser(userClient);
    }

    @Test
    void getUserListTest() {
        feinServiceUser.getUserList();
    }

    @Test
    void getUserByIdTest() {
        feinServiceUser.getUserById(1);
    }

    @Test
    void createUserTest() {
        Usuario newUser= Usuario.builder()
                .name("ajua")
                .age(25)
                .build();
        feinServiceUser.createUser(newUser);
    }

    @Test
    void updateUserTest() {
        int id=8;
        Usuario newUser= Usuario.builder()
                .idUser(id)
                .name("Toribio")
                .age(18)
                .build();
        feinServiceUser.updateUser(newUser,id);
    }

    @Test
    void deleteUserTest() {
        feinServiceUser.deleteUser(9);
    }
}