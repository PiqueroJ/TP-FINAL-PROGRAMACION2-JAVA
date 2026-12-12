package com.Piquero.trabajofinalprog2.repository;

import com.Piquero.trabajofinalprog2.modelos.Cliente;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;


public interface ClienteRepository extends JpaRepository<Cliente, Integer>{
       
    boolean existsByCuil(String cuil);
    boolean existsByEmail(String email);
    
    List<Cliente> findAllByOrderByCantidadPrestamosDesc();
}

