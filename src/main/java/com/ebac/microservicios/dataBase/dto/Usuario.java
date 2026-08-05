package com.ebac.microservicios.dataBase.dto;

import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;
import lombok.Data;

import java.util.ArrayList;
import java.util.List;

@Data
@Entity
@Table(name = "Usuarios")
public class Usuario {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int idUser;
    private String name;
    private int age;
    @OneToMany(mappedBy = "usuario",cascade = CascadeType.ALL)
    @JsonManagedReference
    private List<Phone> phones=new ArrayList<Phone>();
}
