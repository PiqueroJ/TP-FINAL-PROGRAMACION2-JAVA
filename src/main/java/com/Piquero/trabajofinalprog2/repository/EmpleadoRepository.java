package com.Piquero.trabajofinalprog2.repository;


import com.Piquero.trabajofinalprog2.modelos.Empleado;
import com.Piquero.trabajofinalprog2.utilidades.Rol;
import java.util.List;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;


public interface EmpleadoRepository extends JpaRepository<Empleado, Integer>{
    
    boolean existsByCuil(String cuil);
    boolean existsByEmail(String email);
    
    Optional<Empleado> findByUsername(String username);
    boolean existsByUsername(String username);
    
    List<Empleado> findByRol(Rol rol);

}
