package com.ebac.microservicios.renderizado.client.dto.feign;

import com.ebac.microservicios.renderizado.client.dto.Phone;
import com.ebac.microservicios.renderizado.client.dto.ResponseWrapperJava;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Slf4j
@Service
public class FeignServicePhone {
    public final FeignApiPhoneClient feignApiPhoneClient;

    @Autowired
    public FeignServicePhone(FeignApiPhoneClient feignApiPhoneClient) {
        this.feignApiPhoneClient = feignApiPhoneClient;
    }

    public ResponseWrapperJava<List<Phone>> getPhoneList(){

        log.info("Buscando lista de teléfonos...");
        ResponseWrapperJava<List<Phone>> busqueda=feignApiPhoneClient.getPhonesFeign();
        if (!busqueda.isSuccess()){
            log.warn("No existen teléfonos en la base de datos");
            return new ResponseWrapperJava<>();
        }else {
            List<Phone> phones=busqueda.getResponse().getBody().stream().toList();
            phones.forEach(phone-> log.info(phone.toString()));
            return busqueda;
        }

    }

    public ResponseWrapperJava<Phone> getPhoneById(int id) {
        log.info("Buscando teléfono con ID: {} ...",id);
        ResponseWrapperJava<Phone> feignResponse = feignApiPhoneClient.getPhoneId(id);

        if (feignResponse != null && feignResponse.getResponse() != null && feignResponse.getResponse().getBody() != null) {

            Phone phoneFound = feignResponse.getResponse().getBody();
            log.info("Teléfono encontrado con ID {}: {}", id, phoneFound.toString());

            return feignResponse;

        } else {
            log.warn("No se encontraron datos para el ID: {}", id);
            return new ResponseWrapperJava<>();
        }
    }

    public ResponseWrapperJava<Phone> createPhone(Phone phone){
        try {
            log.info("Creando teléfono nuevo...");
            ResponseWrapperJava<Phone> requisito= feignApiPhoneClient.createPhone(phone);
            if (requisito.isSuccess()){
                log.info("Teléfono creado exitosamente!");
                return requisito;
            }else{
                log.error("Error interno en Feign al crear teléfono ...");
                return new ResponseWrapperJava<>();
            }

        }catch (Exception e){
            log.error("Error al crear teléfono nuevo ERROR---> {}",e.getMessage());
            return new ResponseWrapperJava<>();
        }

    }

    public ResponseWrapperJava<Phone> updatePhone(Phone phone,int id){
        log.info("Actualizando teléfono con ID: {} ...",id);
        ResponseWrapperJava<Phone> busqueda=feignApiPhoneClient.getPhoneId(id);
        if (busqueda.isSuccess()) {
            log.info("Teléfono actualizado con éxito!!!");
            return feignApiPhoneClient.updatePhone(phone,id);
        }else{
            log.info("Error al actualizar teléfono...");
            return new ResponseWrapperJava<>();
        }


    }

    public ResponseWrapperJava<Phone> deletePhone(int id){
        log.warn("Eliminando teléfono con ID: {} ...",id);
        ResponseWrapperJava<Phone> busqueda=feignApiPhoneClient.getPhoneId(id);
        if (busqueda.isSuccess()) {
            log.info("Teléfono eliminado exitosamente");
            return feignApiPhoneClient.deletePhoneId(id);
        }else{
            log.error("Teléfono a eliminar inexistente, ID: {}",id);
            return new ResponseWrapperJava<>();
        }

    }
}
