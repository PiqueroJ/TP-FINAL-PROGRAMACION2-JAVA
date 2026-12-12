package com.Piquero.trabajofinalprog2.repository;

import com.Piquero.trabajofinalprog2.modelos.Herramienta;
import java.util.List;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;

public interface HerramientaRepository extends JpaRepository<Herramienta, Integer>{
    
   Optional<Herramienta> findByNombreIgnoreCase(String nombre);
   
   List<Herramienta> findAllByOrderByCantidadTotalAsc();
   
   List<Herramienta> findAllByOrderByCantidadPrestamosDesc();
}
