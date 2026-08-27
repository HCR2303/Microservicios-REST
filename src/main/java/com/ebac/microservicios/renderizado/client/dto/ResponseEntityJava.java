package com.ebac.microservicios.renderizado.client.dto;

import lombok.Data;

import java.util.Map;


@Data
public class ResponseEntityJava<T> {
    T body;
    Map<String,Object> headers;
    String statusCode;
}
