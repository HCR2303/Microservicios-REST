package com.ebac.microservicios.renderizado.client.dto.feign;

import com.ebac.microservicios.renderizado.client.dto.ResponseWrapperJava;
import com.ebac.microservicios.renderizado.client.dto.Usuario;
import feign.Headers;
import feign.Param;
import feign.RequestLine;

import java.util.List;

public interface FeignApiUserClient {

    @RequestLine("GET ")
    ResponseWrapperJava<List<Usuario>> getUsuariosFeign();

    @RequestLine("GET /{id}")
    ResponseWrapperJava<Usuario> getUsuarioId(@Param("id") int id);

    @RequestLine("POST ")
    @Headers({"Content-Type: application/json"})
    ResponseWrapperJava<Usuario> createUsuario(Usuario usuario);

    @RequestLine("PUT /{id}")
    @Headers({"Content-Type: application/json"})
    ResponseWrapperJava<Usuario> updateUsuario(Usuario usuario,@Param("id") int id);

    @RequestLine("DELETE /{id}")
    ResponseWrapperJava<Usuario> deleteUsuarioId(@Param("id") int id);

}
