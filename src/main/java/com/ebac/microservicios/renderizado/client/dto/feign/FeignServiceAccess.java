package com.ebac.microservicios.renderizado.client.dto.feign;

import com.ebac.microservicios.renderizado.client.dto.ResponseWrapperJava;
import com.ebac.microservicios.renderizado.client.dto.UserAccess;

import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Slf4j
@Service
public class FeignServiceAccess {

    public final FeignApiAccessClient apiAccessClient;

    @Autowired
    public FeignServiceAccess(FeignApiAccessClient feignApiAccessClient) {
        this.apiAccessClient = feignApiAccessClient;
    }

    public ResponseWrapperJava<List<UserAccess>> getUsAccessList(){

        log.info("Buscando lista de usuarios...");
        ResponseWrapperJava<List<UserAccess>> busqueda=apiAccessClient.getUsAccessFeign();
        if (!busqueda.isSuccess()){
            log.warn("No existen usuarios en la base de datos");
            return new ResponseWrapperJava<>();
        }else {
            List<UserAccess> users=busqueda.getResponse().getBody();
            users.forEach(user-> log.info(user.toString()));
            return apiAccessClient.getUsAccessFeign();
        }

    }

    public ResponseWrapperJava<UserAccess> getUsAccessById(int id) {
        log.info("Buscando usuario con ID: {} ...",id);
        ResponseWrapperJava<UserAccess> feignResponse = apiAccessClient.getUsAccessId(id);

        if (feignResponse != null && feignResponse.getResponse() != null && feignResponse.getResponse().getBody() != null) {

            UserAccess usuarioEncontrado = feignResponse.getResponse().getBody();
            log.info("Usuario encontrado con ID {}: {}", id, usuarioEncontrado.toString());

            return feignResponse;

        } else {
            log.warn("No se encontraron datos para el ID: {}", id);
            return new ResponseWrapperJava<>();
        }
    }

    public ResponseWrapperJava<UserAccess> getUsAccessByName(String name) {
        log.info("Buscando usuario con UserName: {} ...",name);
        ResponseWrapperJava<UserAccess> feignResponse = apiAccessClient.getUsAccessByName(name);

        if (feignResponse != null && feignResponse.getResponse() != null && feignResponse.getResponse().getBody() != null) {

            UserAccess usuarioEncontrado = feignResponse.getResponse().getBody();
            log.info("Usuario encontrado: {}", usuarioEncontrado.toString());

            return feignResponse;

        } else {
            log.warn("No se encontraron datos para el UserName: {}", name);
            return new ResponseWrapperJava<>();
        }
    }

    public ResponseWrapperJava<UserAccess> createUsAccess(UserAccess usuario){
        ResponseWrapperJava<UserAccess> requisito= new ResponseWrapperJava<>();
        try {
            log.info("Creando usuario nuevo...");
            ResponseWrapperJava<UserAccess> userFound=apiAccessClient.getUsAccessByName(usuario.getUsername());
            if (userFound.isSuccess()){
                requisito.setSuccess(false);
                requisito.setMessage("El usuario que se intenta crear ya existe en la base de datos");
                log.warn("Error al crear un usuario que ya existe");
                return requisito;
            }
            requisito= apiAccessClient.createUsAccess(usuario);
            if (requisito.isSuccess()){
                log.info("Usuario creado exitosamente!");
                return requisito;
            }else{
                log.error("Error interno en Feign al crear usuario ...");
                requisito.setSuccess(false);
                requisito.setMessage("Error con cliente Feign, consulte al administrador");
                return requisito;
            }

        }catch (Exception e){
            log.error("Error al crear usuario nuevo ERROR---> {}",e.getMessage());
            requisito.setSuccess(false);
            requisito.setMessage(e.getMessage());
            return requisito;
        }

    }

    public ResponseWrapperJava<UserAccess> updateUsAccess(UserAccess usuario,int id){
        log.info("Actualizando usuario con ID: {} ...",id);
        ResponseWrapperJava<UserAccess> busqueda=apiAccessClient.getUsAccessId(id);
        if (busqueda.isSuccess()) {
            log.info("Usuario actualizado con éxito!!!");
            return apiAccessClient.updateUsAccess(usuario,id);
        }else{
            log.info("Error al actualizar usuario...");
            return new ResponseWrapperJava<>();
        }


    }

    public ResponseWrapperJava<UserAccess> deleteUsAccess(int id){
        log.warn("Eliminando usuario con ID: {} ...",id);
        ResponseWrapperJava<UserAccess> busqueda=apiAccessClient.getUsAccessId(id);
        if (busqueda.isSuccess()) {
            log.info("Usuario eliminado exitosamente");
            return apiAccessClient.deleteUsAccessId(id);
        }else{
            log.error("Usuario a eliminar inexistente, ID: {}",id);
            return new ResponseWrapperJava<>();
        }

    }

    public Boolean validUser(String userName, String password){
        ResponseWrapperJava<UserAccess> busqueda =apiAccessClient.getUsAccessByName(userName);
        if (busqueda.isSuccess()){
            String realPassword=busqueda.getResponse().getBody().getPassword();
            if (password.equals(realPassword)){
                log.info("Acceso autorizado");
                return true;
            }else {
                log.info("Contraseña incorrecta. Verifique su contraseña");
                return false;
            }
        }else {
            log.warn("Acceso denegado. El usuario {} no está registrado",userName.toUpperCase());
            return false;
        }

    }
}
