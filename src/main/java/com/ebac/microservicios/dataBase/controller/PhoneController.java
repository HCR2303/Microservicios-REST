package com.ebac.microservicios.dataBase.controller;

import com.ebac.microservicios.dataBase.dto.Phone;
import com.ebac.microservicios.dataBase.dto.Usuario;
import com.ebac.microservicios.dataBase.services.PhoneService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.net.URISyntaxException;
import java.util.List;
import java.util.Optional;

public class PhoneController {

    @Autowired
    PhoneService phoneService;

    @GetMapping("/Teléfonos")
    public ResponseWrapper<List<Phone>> getPhoneList(){
        List<Phone> response=phoneService.getListPhone();
        if (response.isEmpty()) {
            return new ResponseWrapper<>(false,"No existen teléfonos",ResponseEntity.noContent().build());
        }else{
            return new ResponseWrapper<>(true, "Lista de teléfonos encontrada",ResponseEntity.ok(response));
        }
    }

    @GetMapping("/Teléfonos/{id}")
    public ResponseEntity<Phone> getPhoneById(@PathVariable Long id){
        Optional<Phone> response=phoneService.getPhoneByID(id);
        return response.map(phone ->
                new ResponseWrapper(true,"Teléfono encontrado",ResponseEntity.ok(response)))
                .orElseGet(
                ()->new ResponseWrapper<>(false,"Teléfono no encontrado",ResponseEntity.notFound().build()));
    }

    @PostMapping("/Teléfonos")
    public ResponseWrapper<Phone> createPhone(@RequestBody Phone phone) throws URISyntaxException {
        phoneService.createPhone(phone);
        return new ResponseWrapper<>(true,"Telefono creado exitosamente",
                ResponseEntity.created(new URI("http://localhost/8081/Teléfonos")).build()) ;
    }

    @PutMapping("/Teléfonos/{id}")
    public ResponseWrapper<Phone> updatePhoneById(@RequestBody Phone phone,@PathVariable Long id){
        Optional<Phone> response=phoneService.getPhoneByID(id);
        if (response.isPresent()){
            phone.setIdPhone(response.get().getIdPhone());
            phoneService.updatePhone(phone);
            return new ResponseWrapper<>(true,"Teléfono actualizado exitosamente",ResponseEntity.accepted().build()) ;
        }else{
            return new ResponseWrapper<>(false,"Teléfono no encontrado",ResponseEntity.notFound().build()) ;
        }
    }

    @DeleteMapping("/Teléfonos/{id}")
    public ResponseWrapper<Phone> deletePhoneById(Long id){
        Optional<Phone> response=phoneService.getPhoneByID(id);
        if (response.isPresent()){
            phoneService.deletePhone(id);
            return new ResponseWrapper<>(true,"Teléfono eliminado exitosamente",ResponseEntity.accepted().build()) ;
        }else {
            return new ResponseWrapper<>(false,"Telefono no encontrado",ResponseEntity.notFound().build());
        }
    }
}
