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
    public ResponseEntity<List<Phone>> getPhoneList(){
        List<Phone> response=phoneService.getListPhone();
        if (response.isEmpty()) {
            return ResponseEntity.noContent().build();
        }else{
            return ResponseEntity.ok(response);
        }
    }

    @GetMapping("/Teléfonos/{id}")
    public ResponseEntity<Phone> getPhoneById(@PathVariable Long id){
        Optional<Phone> response=phoneService.getPhoneByID(id);
        return response.map(ResponseEntity::ok).orElseGet(()->ResponseEntity.notFound().build());
    }

    @PostMapping("/Teléfonos")
    public ResponseEntity<Phone> createPhone(@RequestBody Phone phone) throws URISyntaxException {
        phoneService.createPhone(phone);
        return ResponseEntity.created(new URI("http://localhost/8081/Teléfonos")).build();
    }

    @PutMapping("/Teléfonos/{id}")
    public ResponseEntity<Phone> updatePhoneById(@RequestBody Phone phone,@PathVariable Long id){
        Optional<Phone> response=phoneService.getPhoneByID(id);
        if (response.isPresent()){
            phone.setIdPhone(response.get().getIdPhone());
            phoneService.updatePhone(phone);
            return ResponseEntity.accepted().build();
        }else{
            return ResponseEntity.notFound().build();
        }
    }

    @DeleteMapping("/Teléfonos/{id}")
    public ResponseEntity<Phone> deletePhoneById(Long id){
        Optional<Phone> response=phoneService.getPhoneByID(id);
        if (response.isPresent()){
            phoneService.deletePhone(id);
            return  ResponseEntity.accepted().build();
        }else {
            return ResponseEntity.notFound().build();
        }
    }
}
