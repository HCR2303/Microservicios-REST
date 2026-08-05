package com.ebac.microservicios.dataBase.controller;

import lombok.Data;
import lombok.Getter;
import org.springframework.http.ResponseEntity;

@Getter
public class ResponseWrapper<T> {

    private final boolean success;
    private final String message;
    private final ResponseEntity<T> response;

    public ResponseWrapper(boolean success, String message, ResponseEntity<T> response) {
        this.success = success;
        this.message = message;
        this.response = response;
    }

}
