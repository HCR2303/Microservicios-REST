package com.ebac.microservicios.client.dto.feign;

import com.ebac.microservicios.client.dto.ResponseWrapperJava;
import com.ebac.microservicios.client.dto.Usuario;
import feign.FeignException;
import lombok.Data;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;

import java.util.List;
import java.util.Optional;


@Slf4j
public class FeinServiceUser {

    public final FeignApiUserClient feignApiUserClient;

    @Autowired
    public FeinServiceUser(FeignApiUserClient feignApiUserClient) {
        this.feignApiUserClient = feignApiUserClient;
    }

    public ResponseWrapperJava<List<Usuario>> getUserList(){

        log.info("Buscando lista de usuarios...");
        ResponseWrapperJava<List<Usuario>> busqueda=feignApiUserClient.getUsuariosFeign();
        if (!busqueda.isSuccess()){
            log.warn("No existen usuarios en la base de datos");
            return new ResponseWrapperJava<>();
        }else {
            List<Usuario> users=busqueda.getResponse().getBody();
            users.forEach(user-> log.info(user.toString()));
            return feignApiUserClient.getUsuariosFeign();
        }

    }

    public ResponseWrapperJava<Usuario> getUserById(int id) {
        log.info("Buscando usuario con ID: {} ...",id);
        ResponseWrapperJava<Usuario> feignResponse = feignApiUserClient.getUsuarioId(id);

        if (feignResponse != null && feignResponse.getResponse() != null && feignResponse.getResponse().getBody() != null) {

            Usuario usuarioEncontrado = feignResponse.getResponse().getBody();
            log.info("Usuario encontrado con ID {}: {}", id, usuarioEncontrado.toString());

            return feignResponse;

        } else {
            log.warn("No se encontraron datos para el ID: {}", id);
            return new ResponseWrapperJava<>();
        }
    }

    public ResponseWrapperJava<Usuario> createUser(Usuario usuario){
        try {
            log.info("Creando usuario nuevo...");
            ResponseWrapperJava<Usuario> requisito= feignApiUserClient.createUsuario(usuario);
            if (requisito.isSuccess()){
                log.info("Usuario creado exitosamente!");
                return requisito;
            }else{
                log.error("Error interno en Feign al crear usuario ...");
                return new ResponseWrapperJava<>();
            }

        }catch (Exception e){
            log.error("Error al crear usuario nuevo ERROR---> {}",e.getMessage());
            return new ResponseWrapperJava<>();
        }

    }

    public ResponseWrapperJava<Usuario> updateUser(Usuario usuario,int id){
        log.info("Actualizando usuario con ID: {} ...",id);
        ResponseWrapperJava<Usuario> busqueda=feignApiUserClient.getUsuarioId(id);
        if (busqueda.isSuccess()) {
            log.info("Usuario actualizado con éxito!!!");
            return feignApiUserClient.updateUsuario(usuario,id);
        }else{
            log.info("Error al actualizar usuario...");
            return new ResponseWrapperJava<>();
        }


    }

    public ResponseWrapperJava<Usuario> deleteUser(int id){
        log.warn("Eliminando usuario con ID: {} ...",id);
        ResponseWrapperJava<Usuario> busqueda=feignApiUserClient.getUsuarioId(id);
        if (busqueda.isSuccess()) {
            log.info("Usuario eliminado exitosamente");
            return feignApiUserClient.deleteUsuarioId(id);
        }else{
            log.error("Usuario a eliminar inexistente, ID: {}",id);
            return new ResponseWrapperJava<>();
        }

    }
}
