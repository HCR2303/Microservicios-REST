package com.ebac.microservicios.dataBase.controller;

import com.ebac.microservicios.dataBase.dto.Phone;
import com.ebac.microservicios.dataBase.dto.Usuario;
import com.ebac.microservicios.dataBase.services.PhoneService;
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
public class PhoneController {

    @Autowired
    PhoneService phoneService;

    @GetMapping("/Telefonos")
    public ResponseWrapper<List<Phone>> getPhoneList(){
        List<Phone> response=phoneService.getListPhone();
        if (response.isEmpty()) {
            log.warn("No se tienen almacenados teléfonos en la tabla aun...");
            return new ResponseWrapper<>(false,"No existen teléfonos",ResponseEntity.noContent().build());
        }else{
            log.info("Obteniendo lista de teléfonos...");
            return new ResponseWrapper<>(true, "Lista de teléfonos encontrada",ResponseEntity.ok(response));
        }
    }

    @GetMapping("/Telefonos/{id}")
    public ResponseWrapper<Phone> getPhoneById(@PathVariable Long id){
        Optional<Phone> phoneOptional = phoneService.getPhoneByID(id);
        phoneOptional.ifPresentOrElse(phone -> log.info("Obteniendo información de teléfono con id {} ...",id),
                ()->log.warn("No se encuentra información solicitada ..."));
        return phoneOptional.map(phone ->

                new ResponseWrapper<>(
                        true,
                        "Teléfono encontrado",
                        ResponseEntity.ok(phone)
                )

        ).orElseGet(() ->

                new ResponseWrapper<>(
                        false,
                        "Teléfono no encontrado",
                        ResponseEntity.notFound().build()
                )
        );
    }

    @PostMapping("/Telefonos")
    public ResponseWrapper<Phone> createPhone(@RequestBody Phone phone) throws URISyntaxException {
        phoneService.createPhone(phone);
        log.info("Creando teléfono ...");
        return new ResponseWrapper<>(true,"Telefono creado exitosamente",
                ResponseEntity.created(new URI("http://localhost/8081/Teléfonos")).build()) ;
    }

    @PutMapping("/Telefonos/{id}")
    public ResponseWrapper<Phone> updatePhoneById(@RequestBody Phone phone,@PathVariable Long id){
        Optional<Phone> response=phoneService.getPhoneByID(id);
        if (response.isPresent()){
            phone.setIdPhone(response.get().getIdPhone());
            phoneService.updatePhone(phone);
            log.info("Buscando teléfono con id: {} ",id);
            return new ResponseWrapper<>(true,"Teléfono actualizado exitosamente",ResponseEntity.accepted().build()) ;
        }else{
            log.warn("No se está localizando teléfono con id {} para actualizar",id);
            return new ResponseWrapper<>(false,"Teléfono no encontrado",ResponseEntity.notFound().build()) ;
        }
    }

    @DeleteMapping("/Telefonos/{id}")
    public ResponseWrapper<Phone> deletePhoneById(@PathVariable Long id){
        Optional<Phone> response=phoneService.getPhoneByID(id);
        if (response.isPresent()){
            phoneService.deletePhone(id);
            log.info("Eliminando teléfono con id: {}",id);
            return new ResponseWrapper<>(true,"Teléfono eliminado exitosamente",ResponseEntity.accepted().build()) ;
        }else {
            log.warn("No se está localizando teléfono con id {} para eliminar",id);
            return new ResponseWrapper<>(false,"Teléfono no encontrado",ResponseEntity.notFound().build());
        }
    }
}
