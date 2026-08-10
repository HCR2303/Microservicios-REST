package com.ebac.microservicios.client.dto.restTemplate;

import com.ebac.microservicios.client.dto.Usuario;
import com.ebac.microservicios.client.dto.ResponseWrapperJava;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import tools.jackson.core.type.TypeReference;
import tools.jackson.databind.ObjectMapper;

import java.util.List;

@Slf4j
@Service
public class RestTamplateService {
    private final RestTemplateClient restTemplateClient;
    private final ObjectMapper objectMapper;

    public RestTamplateService(RestTemplateClient restTemplateClient, ObjectMapper objectMapper) {
        this.restTemplateClient = restTemplateClient;
        this.objectMapper = objectMapper;
    }

    public void getUsers(){
        String users= restTemplateClient.getUsers();
        ResponseWrapperJava<List<Usuario>> usuarios=objectMapper.readValue(users, new TypeReference<>(){});
        if (usuarios.isSuccess()){
            log.info("Lista de usuarios obtenida:");

            //Aqui es donde se define que el lo que se obbtiene de la respuesta
            usuarios.getResponse().getBody().forEach(System.out::println);
        }
    }

    public void getUserById(int id){
        String user= restTemplateClient.getUserById(id);
        if (!user.isEmpty()){
            ResponseWrapperJava<Usuario> usuario=objectMapper.readValue(user,new TypeReference<>(){});
            if (usuario.isSuccess()){
                log.info(usuario.getResponse().getBody().toString());
            }
        }else{
            log.warn("Usuario con ID: {} no encontrado", id);
        }
    }

     public void createUser (Usuario usuario){
        restTemplateClient.createUser(usuario);
        log.info("Usuario creado: {}",usuario.toString());
     }

     public void updateUser (Usuario usuario, int id){
        restTemplateClient.updateUser(usuario,id);
        log.info("Usuario con ID: {} actualizado a {}", id,usuario.toString());
     }

     public void deleteUser (int id){
        Long idLong= (long) id;
        restTemplateClient.deleteUser(idLong);
        String user= restTemplateClient.getUserById(id);
        log.info("USUARIO--> {} eliminado",user);
     }
}
