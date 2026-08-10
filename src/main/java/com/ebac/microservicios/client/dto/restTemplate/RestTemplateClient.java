package com.ebac.microservicios.client.dto.restTemplate;

import com.ebac.microservicios.client.dto.Usuario;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.HttpServerErrorException;
import org.springframework.web.client.RestClientException;
import org.springframework.web.client.RestTemplate;

@Slf4j
public class RestTemplateClient {


    private final RestTemplate restTemplate;

    public RestTemplateClient(RestTemplate restTemplate) {
        this.restTemplate = restTemplate;
    }

    private final String url="http://localhost:8081/Usuarios";

    public String getUsers(){
        ResponseEntity<String> responseEntity = restTemplate.getForEntity(url, String.class);
        if (responseEntity.getStatusCode().equals(HttpStatus.OK)){
            log.info("Obtenido lista de usuarios de {} ...",url);
            return responseEntity.getBody();
        }
        log.error("Error al obtener usuarios de {}",url);
        return "";
    }

    public String getUserById(int id){
        String urlConsulta=url+"/"+id;
        ResponseEntity<String> responseEntity = restTemplate.getForEntity(urlConsulta, String.class);
        if (responseEntity.getStatusCode().equals(HttpStatus.OK)){
            log.info("Obtenido usuario con ID: {} ...",id);
            return responseEntity.getBody();
        }
        log.error("Error al obtener usuario de {}",url);
        return "";
    }

    public String createUser(Usuario usuario){
        ResponseEntity<String> responseEntity=restTemplate.postForEntity(url,usuario,String.class);
        if (responseEntity.getStatusCode().equals(HttpStatus.CREATED)){
            log.info("Creando usuario nuevo en {} ...",url);
            return responseEntity.getBody();
        }
        log.error("Error al crear usuario {}", usuario);
        return "";
    }

    public void updateUser(Usuario usuario,int id){
        String urlConsulta=url+"/"+id;
        restTemplate.put(urlConsulta,usuario);
        log.warn("Actualizando usuario con ID: {} ...", id);
    }

    public void deleteUser(Long id) {
        String urlConsulta = url + "/" + id;

        try {
            log.warn("Solicitando eliminación de usuario con ID: {} en la ruta: {}", id, urlConsulta);

            restTemplate.delete(urlConsulta);

            log.info("Usuario con ID: {} eliminado exitosamente.", id);

        } catch (Exception e) {
            log.error("Error del cliente al intentar eliminar el usuario {}. Mensaje: {}",
                    id, e.getMessage());
        }
    }
}
