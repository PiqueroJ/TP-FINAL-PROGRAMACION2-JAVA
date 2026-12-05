package com.Piquero.trabajofinalprog2.repository;


import com.Piquero.trabajofinalprog2.modelos.Empleado;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;


public interface EmpleadoRepository extends JpaRepository<Empleado, Integer>{
    
    boolean existsByCuil(String cuil);
    boolean existsByEmail(String email);
}
