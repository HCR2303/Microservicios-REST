package com.ebac.microservicios.dataBase.repository;

import com.ebac.microservicios.dataBase.dto.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<Usuario, Long> {
}
