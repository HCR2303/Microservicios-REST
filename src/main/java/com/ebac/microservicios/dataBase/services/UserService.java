package com.ebac.microservicios.dataBase.services;

import com.ebac.microservicios.dataBase.dto.Phone;
import com.ebac.microservicios.dataBase.dto.Usuario;
import com.ebac.microservicios.dataBase.repository.UserRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Slf4j
@Service
public class UserService {

    @Autowired
    UserRepository userRepository;

    public Usuario createUser (Usuario usuario) {
        try {
            userRepository.save(usuario);
            log.info("Creación exitosa {}",usuario.getName().toUpperCase());
            return usuario;
        } catch (Exception e) {
            log.error("Posible error con el servidor {}",e.getMessage());
            throw new RuntimeException(e);
        }
    }

    public Optional<Usuario> getUserByID (Long id){
        return  userRepository.findById(id);
    }

    public List<Usuario> getListUsers (){
        return userRepository.findAll();
    }

    public Usuario updateUser (Usuario usuario){
        return userRepository.save(usuario);
    }

    public void deleteUser(Long id) {
        userRepository.findById(id).ifPresent(userRepository::delete);
    }
}
