package com.ebac.microservicios.renderizado.client.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.RequiredArgsConstructor;

import java.util.ArrayList;
import java.util.List;
@Builder
@Data
@AllArgsConstructor
@RequiredArgsConstructor
public class Usuario {
    private int idUser;
    private String name;
    private int age;
    private List<Phone> phones=new ArrayList<Phone>();

    public static Usuario sinDatos(){
        Phone phone= Phone.builder()
                .idPhone(0)
                .kindPhone("")
                .ladaPhone(0)
                .number("")
                .build();
        return Usuario.builder()
                .name("")
                .age(0)
                .phones(List.of(phone))
                .build();
    }
}
