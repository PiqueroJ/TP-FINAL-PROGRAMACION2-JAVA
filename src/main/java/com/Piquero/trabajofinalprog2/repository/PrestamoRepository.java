package com.Piquero.trabajofinalprog2.repository;

import com.Piquero.trabajofinalprog2.modelos.Prestamo;
import com.Piquero.trabajofinalprog2.utilidades.EstadoPrestamo;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;


public interface PrestamoRepository extends JpaRepository<Prestamo, Integer>{
       
    boolean existsByClienteId(Integer clienteID);
    
    List<Prestamo> findByEstado(EstadoPrestamo estado);
    
    List<Prestamo> findAllByOrderByImporteTotalDesc();
}
