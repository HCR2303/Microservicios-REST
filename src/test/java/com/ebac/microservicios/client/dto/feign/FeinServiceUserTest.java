package com.ebac.microservicios.client.dto.feign;

import com.ebac.microservicios.renderizado.client.dto.Usuario;
import com.ebac.microservicios.renderizado.client.dto.feign.FeignApiUserClient;
import com.ebac.microservicios.renderizado.client.dto.feign.FeinServiceUser;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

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
        feinServiceUser.getUserById(3);
    }

    @Test
    void createUserTest() {
        Usuario newUser= Usuario.builder()
                .name("Ajua1")
                .age(25)
                .build();
        feinServiceUser.createUser(newUser);
    }

    @Test
    void updateUserTest() {
        int id=2;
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