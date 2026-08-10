package com.ebac.microservicios.client.dto;

import lombok.Data;

@Data
public class ResponseWrapperJava <T>{
    private boolean success;
    private String message;
    private ResponseEntityJava<T> response;

}
