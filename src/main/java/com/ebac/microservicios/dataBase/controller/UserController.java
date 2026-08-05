package com.ebac.microservicios.dataBase.controller;

import com.ebac.microservicios.dataBase.dto.Usuario;
import com.ebac.microservicios.dataBase.services.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.net.URISyntaxException;
import java.util.List;
import java.util.Optional;


@RestController
public class UserController {

    @Autowired
    UserService userService;

    @GetMapping("/Usuarios")
    public ResponseWrapper<List<Usuario>> getUserList(){
        List<Usuario> response=userService.getListUsers();
        if (response.isEmpty()) {
            return new ResponseWrapper<>(false, "No hay lista de usuarios",ResponseEntity.noContent().build()) ;
        }else{
            return new ResponseWrapper<>(true,"Lista de usuarios encontrada",ResponseEntity.ok(response)) ;
        }
    }

    @GetMapping("/Usuarios/{id}")
    public ResponseEntity<Usuario> getUserById(@PathVariable Long id){
        Optional<Usuario> response=userService.getUserByID(id);
        return response.map(ResponseEntity::ok).orElseGet(()->ResponseEntity.notFound().build());
    }

    @PostMapping("/Usuarios")
    public ResponseEntity<Usuario> createUser(@RequestBody Usuario usuario) throws URISyntaxException {
        userService.createUser(usuario);
        return ResponseEntity.created(new URI("http://localhost/8081/usuarios")).build();
    }

    @PutMapping("/Usuarios/{id}")
    public ResponseEntity<Usuario> updateUserById(@RequestBody Usuario usuario,@PathVariable Long id){
        Optional<Usuario> userOptional=userService.getUserByID(id);
        if (userOptional.isPresent()){
            usuario.setIdUser(userOptional.get().getIdUser());
            userService.updateUser(usuario);
            return ResponseEntity.accepted().build();
        }else{
            return ResponseEntity.notFound().build();
        }
    }

    @DeleteMapping("/Usuarios/{id}")
    public ResponseEntity<Usuario> deleteUserById(Long id){
        Optional<Usuario> usuario =userService.getUserByID(id);
        if (usuario.isPresent()){
            userService.deleteUser(id);
            return  ResponseEntity.accepted().build();
        }else {
            return ResponseEntity.notFound().build();
        }
    }
}
