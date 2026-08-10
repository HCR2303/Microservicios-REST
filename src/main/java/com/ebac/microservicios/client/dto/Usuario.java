package com.ebac.microservicios.client.dto;

import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;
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
}
