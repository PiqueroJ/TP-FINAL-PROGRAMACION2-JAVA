package com.Piquero.trabajofinalprog2.repository;

import com.Piquero.trabajofinalprog2.modelos.Prestamo;
import org.springframework.data.jpa.repository.JpaRepository;


public interface PrestamoRepository extends JpaRepository<Prestamo, Integer>{
       
    boolean existsByClienteId(Integer clienteID);
}
