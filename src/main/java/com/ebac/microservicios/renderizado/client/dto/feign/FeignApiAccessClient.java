package com.ebac.microservicios.renderizado.client.dto.feign;

import com.ebac.microservicios.renderizado.client.dto.ResponseWrapperJava;
import com.ebac.microservicios.renderizado.client.dto.UserAccess;

import feign.Headers;
import feign.Param;
import feign.RequestLine;

import java.util.List;


public interface FeignApiAccessClient {

    @RequestLine("GET ")
    ResponseWrapperJava<List<UserAccess>> getUsAccessFeign();

    @RequestLine("GET /{id}")
    ResponseWrapperJava<UserAccess> getUsAccessId(@Param("id") int id);

    @RequestLine("GET /Name/{name}")
    ResponseWrapperJava<UserAccess> getUsAccessByName(@Param("name") String name);

    @RequestLine("POST ")
    @Headers({"Content-Type: application/json"})
    ResponseWrapperJava<UserAccess> createUsAccess(UserAccess usuario);

    @RequestLine("PUT /{id}")
    @Headers({"Content-Type: application/json"})
    ResponseWrapperJava<UserAccess> updateUsAccess(UserAccess usuario,@Param("id") int id);

    @RequestLine("DELETE /{id}")
    ResponseWrapperJava<UserAccess> deleteUsAccessId(@Param("id") int id);
}
