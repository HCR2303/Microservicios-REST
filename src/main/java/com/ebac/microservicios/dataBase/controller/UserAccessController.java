package com.ebac.microservicios.dataBase.controller;

import com.ebac.microservicios.dataBase.dto.UserAccess;
import com.ebac.microservicios.dataBase.services.UserAccessService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.net.URISyntaxException;
import java.util.List;
import java.util.Optional;

@Slf4j
@RestController
public class UserAccessController {

    @Autowired
    UserAccessService userAccessService;

    @GetMapping("/Access")
    public ResponseWrapper<List<UserAccess>> getUserAList(){
        List<UserAccess> response=userAccessService.getUserListAccess();
        if (response.isEmpty()) {
            log.info("Consulta a tabla Accesos exitosa");
            return new ResponseWrapper<>(false, "No hay lista de usuarios", ResponseEntity.noContent().build()) ;
        }else{
            log.warn("Consulta a tabla Accesos exitosa, sin obtención de resultados");
            return new ResponseWrapper<>(true,"Lista de usuarios encontrada",ResponseEntity.ok(response)) ;
        }
    }

    @GetMapping("/Access/{id}")
    public ResponseWrapper<UserAccess> getUserById(@PathVariable Long id){
        Optional<UserAccess> response=userAccessService.getUserAccessById(id);
        response.ifPresentOrElse(user->log.info("Buscando USUARIO: {}",user.getUsername()),()->log.warn("Id: {} no localizado en tabla USUARIOS",id));
        return response.map(user->
                        new ResponseWrapper<>(true,"Usuario encontrado",ResponseEntity.ok(user)))
                .orElseGet(()->
                        new ResponseWrapper<>(false,"Usuario no encontrado", ResponseEntity.notFound().build()));
    }

    @GetMapping("/Access/Name/{name}")
    public ResponseWrapper<UserAccess> getUserByName(@PathVariable String name){
        Optional<UserAccess> response=userAccessService.getUserAccessByName(name);
        response.ifPresentOrElse(user->log.info("Buscando USUARIO: {}",user.getUsername()),()->log.warn("Username: {} no localizado en tabla USUARIOS",name));
        return response.map(user->
                        new ResponseWrapper<>(true,"Usuario encontrado",ResponseEntity.ok(user)))
                .orElseGet(()->
                        new ResponseWrapper<>(false,"Usuario no encontrado", ResponseEntity.notFound().build()));
    }

    @PostMapping("/Access")
    public ResponseWrapper<UserAccess> createUser(@RequestBody UserAccess usuario) throws URISyntaxException {
        userAccessService.createUserAccess(usuario);
        ResponseEntity<UserAccess> responseEntity= ResponseEntity.created(new URI("http://localhost:8081/Accesos")).build();
        log.info("Creando usuario {} ...",usuario);
        return new ResponseWrapper<>(true,"Usuario creado exitosamente", responseEntity);

    }

    @PutMapping("/Access/{id}")
    public ResponseWrapper<UserAccess> updateUserById(@RequestBody UserAccess usuario,@PathVariable Long id){
        Optional<UserAccess> userOptional=userAccessService.getUserAccessById(id);
        if (userOptional.isPresent()){
            usuario.setIdAccess(userOptional.get().getIdAccess());
            userAccessService.updateUserAccess(usuario);
            log.info("Actualizando usuario...");
            return new ResponseWrapper<>(true,"Usuario actualizado exitosamente",ResponseEntity.accepted().build()) ;
        }else{
            log.warn("No se logra localizar usuario con id {} para actualizar...",id);
            return new ResponseWrapper<>(false, "No se encuentra usuario para actualizar",ResponseEntity.notFound().build());
        }
    }

    @DeleteMapping("/Access/{id}")
    public ResponseWrapper<UserAccess> deleteUserById(@PathVariable Long id){
        Optional<UserAccess> usuario =userAccessService.getUserAccessById(id);
        if (usuario.isPresent()){
            userAccessService.deleteUserAccessById(id);
            log.info("Eliminando usuario...");
            return  new ResponseWrapper<>(true, "Usuario eliminado con exito",ResponseEntity.accepted().build());
        }else {
            log.warn("No se logra localizar usuario con id {} para eliminación ...",id);
            return new ResponseWrapper<>(false,"Usuario no encontrado",ResponseEntity.notFound().build());
        }
    }
}
