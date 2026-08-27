package com.ebac.microservicios.dataBase.repository;

import com.ebac.microservicios.dataBase.dto.UserAccess;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface AccesoRepository extends JpaRepository<UserAccess,Long> {

    //Esto hace un simil a SELECT * FROM ['Access'] WHERE ['Username']=username
    Optional<UserAccess> findByUsername(String username);
}
