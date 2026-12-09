package com.Piquero.trabajofinalprog2.repository;

import com.Piquero.trabajofinalprog2.modelos.ItemPrestamo;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;


public interface ItemRepository extends JpaRepository<ItemPrestamo, Long>{
    
     boolean existsByHerramientaId(Integer herramientaId);
}
