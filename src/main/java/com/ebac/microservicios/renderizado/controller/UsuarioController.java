package com.ebac.microservicios.renderizado.controller;


import com.ebac.microservicios.renderizado.client.dto.Phone;
import com.ebac.microservicios.renderizado.client.dto.ResponseWrapperJava;
import com.ebac.microservicios.renderizado.client.dto.Usuario;
import com.ebac.microservicios.renderizado.client.dto.feign.FeignServicePhone;
import com.ebac.microservicios.renderizado.client.dto.feign.FeinServiceUser;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.Objects;


@Slf4j
@Controller
public class UsuarioController {

    @Autowired
    FeinServiceUser userService;

    @Autowired
    FeignServicePhone phoneService;

    @GetMapping("/userCard")
    public String infoUser(@RequestParam(value = "idusuario",required = false) String idUsuario, Model model) {
        // 1. Conversión de parámetros y consulta

        int idUser = Integer.parseInt(idUsuario);
        ResponseWrapperJava<Usuario> busqueda = userService.getUserById(idUser);

        // 2. Inyección de datos al modelo para el fragmento
        if (busqueda.isSuccess()) {
            model.addAttribute("userFound", busqueda.getResponse().getBody());
        }

        // 3. Retorno estricto del bloque HTML específico (Archivo :: Fragmento)
        return "UsuarioCard :: profileUserCard";
    }

    @GetMapping("/formulario")
    public String registerUser(@RequestParam(value = "idusuario",required = false) String idUsuario, Model model) {
        // 1. Conversión de parámetros y consulta

        int idUser = Integer.parseInt(idUsuario);
        ResponseWrapperJava<Usuario> busqueda = userService.getUserById(idUser);

        // 2. Inyección de datos al modelo para el fragmento
        if (busqueda.isSuccess()) {
            model.addAttribute("userFound", busqueda.getResponse().getBody());
        }

        return "RegisterUser :: formUser";
    }


    @PostMapping("/save-user")
    public String procesarFormulario(
            @ModelAttribute("userFound") Usuario usuario,
            @RequestParam(value = "idusuario", required = false) String idUsuario,
            Model model) {
        Usuario userSend;
        if (Objects.isNull(usuario)){
            userSend=Usuario.sinDatos();
        }

        int idUser = (idUsuario == null || idUsuario.isEmpty()) ? 0 : Integer.parseInt(idUsuario);
        log.info("ID usuario: {}", idUser);

        if (idUser == 0) {
            userSend=usuario;
            ResponseWrapperJava<Usuario> creado = userService.createUser(userSend);

            if (creado.isSuccess()) {
                log.info("Se crea usuario nuevo user: {}", usuario.getName().toUpperCase());

                model.addAttribute("userFound", userSend);
                model.addAttribute("mensajeExito", "Usuario creado correctamente.");
            } else {
                log.error("Error al crear usuario");
                // 3. Retorno seguro del objeto original para no perder datos tipeados
                model.addAttribute("userFound", userSend);
                model.addAttribute("mensajeError", "Ocurrió un error al intentar crear el usuario.");
            }
        } else {
            ResponseWrapperJava<Usuario> actualizado = userService.updateUser(usuario, idUser);
            userSend=usuario;
            userSend.setIdUser(idUser);
            if (actualizado.isSuccess()) {
                log.info("Se actualiza usuario: {}", usuario.getName().toUpperCase());

                model.addAttribute("userFound", userSend);
                model.addAttribute("mensajeExito", "Usuario actualizado correctamente.");
            } else {
                log.error("Error al actualizar usuario");
                model.addAttribute("userFound", userSend);
                model.addAttribute("mensajeError", "Ocurrió un error al intentar actualizar el usuario.");
            }
        }

        return "RegisterUser :: formUser";
    }

    @ResponseBody
    @DeleteMapping("/eliminar-user")
    public ResponseEntity<String> deleteUser(@RequestParam("idusuario") String idUsuario) {

        // 1. Conversión de parámetros
        int idUser = Integer.parseInt(idUsuario);

        // 2. Ejecución del servicio
        ResponseWrapperJava<Usuario> busqueda = userService.deleteUser(idUser);

        // 3. Evaluación y respuesta REST
        if (busqueda.isSuccess()) {
            log.info("Usuario eliminado con éxito, ID: {}", idUsuario);
            return ResponseEntity.ok("Usuario eliminado correctamente");
        } else {
            log.warn("Fallo al eliminar el usuario, ID: {}", idUsuario);
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Fallo al eliminar el usuario");
        }
    }

    @GetMapping("/nuevo-usuario") // O la ruta que usted utilice para abrir el formulario vacío
    public String mostrarFormularioNuevo(Model model) {

        Usuario usuarioVacio = Usuario.sinDatos();

        model.addAttribute("userFound", usuarioVacio);

        return "RegisterUser :: formUser";
    }

    @ResponseBody
    @DeleteMapping("/eliminar-phone")
    public ResponseEntity<String> deletePhone(@RequestParam("idphone") String idTelefono) {

        // 1. Conversión de parámetros
        int idPhone = Integer.parseInt(idTelefono);

        // 2. Ejecución del servicio
        ResponseWrapperJava<Phone> busqueda = phoneService.deletePhone(idPhone);

        // 3. Evaluación y respuesta REST
        if (busqueda.isSuccess()) {
            log.info("Telefono eliminado con éxito, ID: {}", idPhone);
            return ResponseEntity.ok("Usuario eliminado correctamente");
        } else {
            log.warn("Fallo al eliminar el Telefono, ID: {}", idTelefono);
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Fallo al eliminar el usuario");
        }
    }
}
