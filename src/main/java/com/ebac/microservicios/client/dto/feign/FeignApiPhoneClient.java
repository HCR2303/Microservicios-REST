package com.ebac.microservicios.client.dto.feign;

import com.ebac.microservicios.client.dto.Phone;
import com.ebac.microservicios.client.dto.ResponseWrapperJava;
import feign.Headers;
import feign.Param;
import feign.RequestLine;

import java.util.List;

public interface FeignApiPhoneClient {
    @RequestLine("GET ")
    ResponseWrapperJava<List<Phone>> getPhonesFeign();

    @RequestLine("GET /{id}")
    ResponseWrapperJava<Phone> getPhoneId(@Param("id") int id);

    @RequestLine("POST ")
    @Headers({"Content-Type: application/json"})
    ResponseWrapperJava<Phone> createPhone(Phone phone);

    @RequestLine("PUT /{id}")
    @Headers({"Content-Type: application/json"})
    ResponseWrapperJava<Phone> updatePhone(Phone phone,@Param("id") int id);

    @RequestLine("DELETE /{id}")
    ResponseWrapperJava<Phone> deletePhoneId(@Param("id") int id);
}
