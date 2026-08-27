package com.ebac.microservicios.dataBase.dto;

import jakarta.persistence.*;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;

@Data
@Entity
@Table(name = "Access")
public class UserAccess {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int idAccess;

    @Column(name = "username", nullable = false, unique = true)
    private String username;

    private String password;

}
