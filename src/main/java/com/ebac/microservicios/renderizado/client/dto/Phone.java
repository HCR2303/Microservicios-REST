package com.ebac.microservicios.renderizado.client.dto;


import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.RequiredArgsConstructor;

@Builder
@Data
@AllArgsConstructor
@RequiredArgsConstructor
public class Phone {
    private int idPhone;
    private String kindPhone;
    private int ladaPhone;
    private String number;
    private Usuario usuario;
}
