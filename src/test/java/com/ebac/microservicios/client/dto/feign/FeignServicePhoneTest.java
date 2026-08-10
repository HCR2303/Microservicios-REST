package com.ebac.microservicios.client.dto.feign;

import com.ebac.microservicios.client.dto.Phone;

import com.ebac.microservicios.client.dto.Usuario;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import static org.junit.jupiter.api.Assertions.*;

class FeignServicePhoneTest {

    public static FeignServicePhone feignServicePhone;

    @BeforeEach
    void setUp() {
        AnnotationConfigApplicationContext context=new AnnotationConfigApplicationContext();
        context.scan("com.ebac.microservicios.client.dto.feign");
        context.refresh();

        FeignApiPhoneClient phoneClient= (FeignApiPhoneClient) context.getBean("phoneClientFeign");
        feignServicePhone=new FeignServicePhone(phoneClient);
    }

    @Test
    void getPhoneList() {
        feignServicePhone.getPhoneList();
    }

    @Test
    void getPhoneById() {
        feignServicePhone.getPhoneById(1);
    }

    @Test
    void createPhone() {
        Phone newPhone= Phone.builder()
                .number("722 556 7732")
                .ladaPhone(01)
                .kindPhone("mobile")
                .usuario(Usuario.builder()
                        .idUser(1)
                        .build())
                .build();
        feignServicePhone.createPhone(newPhone);
    }

    @Test
    void updatePhone() {
        int id=1;
        Phone newPhone= Phone.builder()
                .idPhone(id)
                .number("722 556 7732")
                .ladaPhone(01)
                .kindPhone("home")
                .build();
        feignServicePhone.updatePhone(newPhone,id);
    }

    @Test
    void deletePhone() {
        feignServicePhone.deletePhone(1);
    }
}