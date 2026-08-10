package com.ebac.microservicios.dataBase.services;

import com.ebac.microservicios.dataBase.dto.Phone;
import com.ebac.microservicios.dataBase.repository.PhoneRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Slf4j
@Service
public class PhoneService {

    @Autowired
    PhoneRepository phoneRepository;

    public Phone createPhone (Phone phone) {
        try {
            phoneRepository.save(phone);
            log.info("Creación exitosa {}",phone);
            return phone;
        } catch (Exception e) {
            log.info("Posible error con el servidor {}",e.getMessage());
            throw new RuntimeException(e);
        }
    }

    public Optional<Phone> getPhoneByID (Long id){
        return  phoneRepository.findById(id);
    }

    public List<Phone> getListPhone (){
        return phoneRepository.findAll();
    }

    public Phone updatePhone (Phone phone){
        return phoneRepository.save(phone);
    }

    public void deletePhone(Long id) {
        phoneRepository.findById(id).ifPresent(phoneRepository::delete);
    }
}
