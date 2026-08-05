package com.ebac.microservicios.dataBase.repository;

import com.ebac.microservicios.dataBase.dto.Phone;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PhoneRepository extends JpaRepository<Phone, Long> {

}
