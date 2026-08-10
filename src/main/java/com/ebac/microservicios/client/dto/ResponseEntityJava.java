package com.ebac.microservicios.client.dto;

import lombok.Data;

import java.util.Map;


@Data
public class ResponseEntityJava<T> {
    T body;
    Map<String,Object> headers;
    String statusCode;
}
