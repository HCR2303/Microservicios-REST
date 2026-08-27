package com.ebac.microservicios.dataBase.services;

import com.ebac.microservicios.dataBase.dto.UserAccess;
import com.ebac.microservicios.dataBase.repository.AccesoRepository;

import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Slf4j
@Service
public class UserAccessService {

    @Autowired
    AccesoRepository accessRepository;

    public List<UserAccess> getUserListAccess(){
        List<UserAccess> users=accessRepository.findAll();
        if (users.isEmpty()){
            log.warn("Aun no se cuenta con registros para acceso...");
            return new ArrayList<>();
        }
        return users;
    }

    public Optional<UserAccess> getUserAccessById(Long id){
        return accessRepository.findById(id);
    }

    public Optional<UserAccess> getUserAccessByName(String name){
        return accessRepository.findByUsername(name);
    }

    public UserAccess createUserAccess(UserAccess userAccess){
        return accessRepository.save(userAccess);
    }

    public UserAccess updateUserAccess(UserAccess userAccess){
        return accessRepository.save(userAccess);
    }

    public void deleteUserAccessById(Long id){
        accessRepository.findById(id).ifPresent(accessRepository::delete);
    }
}
