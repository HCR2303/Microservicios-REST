package com.ebac.microservicios.dataBase.controller;

import com.ebac.microservicios.dataBase.dto.Usuario;
import com.ebac.microservicios.dataBase.services.UserService;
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
public class UserController {

    @Autowired
    UserService userService;

    @GetMapping("/Usuarios")
    public ResponseWrapper<List<Usuario>> getUserList(){
        List<Usuario> response=userService.getListUsers();
        if (response.isEmpty()) {
            log.info("Consulta a tabla Usuarios exitosa");
            return new ResponseWrapper<>(false, "No hay lista de usuarios",ResponseEntity.noContent().build()) ;
        }else{
            log.warn("Consulta a tabla Usuarios exitosa, sin obtención de resultados");
            return new ResponseWrapper<>(true,"Lista de usuarios encontrada",ResponseEntity.ok(response)) ;
        }
    }

    @GetMapping("/Usuarios/{id}")
    public ResponseWrapper<Usuario> getUserById(@PathVariable Long id){
        Optional<Usuario> response=userService.getUserByID(id);
        response.ifPresentOrElse(user->log.info("Buscando USUARIO: {}",user.getName()),()->log.warn("Id: {} no localizado en tabla USUARIOS",id));
        return response.map(user->
            new ResponseWrapper<>(true,"Usuario encontrado",ResponseEntity.ok(user)))
            .orElseGet(()->
            new ResponseWrapper<>(false,"Usuario no encontrado", ResponseEntity.notFound().build()));
    }

    @PostMapping("/Usuarios")
    public ResponseWrapper<Usuario> createUser(@RequestBody Usuario usuario) throws URISyntaxException {
        userService.createUser(usuario);
        ResponseEntity<Usuario> responseEntity= ResponseEntity.created(new URI("http://localhost:8081/Usuarios")).build();
        log.info("Creando usuario {} ...",usuario);
        return new ResponseWrapper<>(true,"Usuario creado exitosamente", responseEntity);

    }

    @PutMapping("/Usuarios/{id}")
    public ResponseWrapper<Usuario> updateUserById(@RequestBody Usuario usuario,@PathVariable Long id){
        Optional<Usuario> userOptional=userService.getUserByID(id);
        if (userOptional.isPresent()){
            usuario.setIdUser(userOptional.get().getIdUser());
            userService.updateUser(usuario);
            log.info("Actualizando usuario...");
            return new ResponseWrapper<>(true,"Usuario actualizado exitosamente",ResponseEntity.accepted().build()) ;
        }else{
            log.warn("No se logra localizar usuario con id {} para actualizar...",id);
            return new ResponseWrapper<>(false, "No se encuentra usuario para actualizar",ResponseEntity.notFound().build());
        }
    }

    @DeleteMapping("/Usuarios/{id}")
    public ResponseWrapper<Usuario> deleteUserById(@PathVariable Long id){
        Optional<Usuario> usuario =userService.getUserByID(id);
        if (usuario.isPresent()){
            userService.deleteUser(id);
            log.info("Eliminando usuario...");
            return  new ResponseWrapper<>(true, "Usuario eliminado con exito",ResponseEntity.accepted().build());
        }else {
            log.warn("No se logra localizar usuario con id {} para eliminación ...",id);
            return new ResponseWrapper<>(false,"Usuario no encontrado",ResponseEntity.notFound().build());
        }
    }
}
