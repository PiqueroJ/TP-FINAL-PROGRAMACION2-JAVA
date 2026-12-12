package com.Piquero.trabajofinalprog2.service;

import com.Piquero.trabajofinalprog2.modelos.Herramienta;
import com.Piquero.trabajofinalprog2.repository.HerramientaRepository;
import com.Piquero.trabajofinalprog2.repository.ItemRepository;
import com.Piquero.trabajofinalprog2.utilidades.EstadoHerramientas;
import java.util.List;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class HerramientaService {
    
    private final HerramientaRepository herramientaRepository;
    private final ItemRepository itemPrestamoRepository;

    public HerramientaService(HerramientaRepository herramientaRepository, ItemRepository itemPrestamoRepository) {
        this.herramientaRepository = herramientaRepository;
        this.itemPrestamoRepository = itemPrestamoRepository;
    }

    @Transactional 
    public Herramienta registrar(Herramienta herramienta){   
        herramienta.setEstado(EstadoHerramientas.DISPONIBLE);
        herramienta.setCantidadDisponible(herramienta.getCantidadTotal());
        herramienta.setCantidadPrestada(0);
        herramienta.setCantidadPrestamos(0);
        return herramientaRepository.save(herramienta);
    }
    
    @Transactional(readOnly = true)
    public List<Herramienta> listar() {
        return herramientaRepository.findAll();
    }
    
    @Transactional(readOnly = true)
    public List<Herramienta> listarStock() {
        return herramientaRepository.findAllByOrderByCantidadTotalAsc();
    }
    
    @Transactional(readOnly = true)
    public List<Herramienta> listarPorPrestamos() {
        return herramientaRepository.findAllByOrderByCantidadPrestamosDesc();
    }
    
     @Transactional(readOnly = true)
      public Herramienta buscarPorId(Integer id){
        return herramientaRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException(
                        "No existe la herramienta con el ID " + id));
    }
    
    @Transactional
    public Herramienta modificar(Integer id, Herramienta datos){
        Herramienta existente = buscarPorId(id);
        existente.setNombre(datos.getNombre());
        existente.setDescripcion(datos.getDescripcion());
        existente.setCategoria(datos.getCategoria());
        existente.setMarca(datos.getMarca());
        existente.setModelo(datos.getModelo());
        existente.setPrecioDia(datos.getPrecioDia());
        existente.setCantidadTotal(datos.getCantidadTotal());
        return herramientaRepository.save(existente);
    }
    
    @Transactional
    public Herramienta cambiarEstado(Integer id){
        Herramienta existente = buscarPorId(id);
        if(existente.getEstado().equals(EstadoHerramientas.DISPONIBLE)){
            existente.setEstado(EstadoHerramientas.DE_BAJA);
        }else{
            existente.setEstado(EstadoHerramientas.DISPONIBLE);
        }
        return herramientaRepository.save(existente);
    }
    
    @Transactional
    public void eliminarPorId(Integer id){
        if (itemPrestamoRepository.existsByHerramientaId(id)) {
        throw new IllegalArgumentException(
            "No se puede eliminar: la herramienta tiene préstamos asociados");
         }
        herramientaRepository.delete(buscarPorId(id));
    }
    
    
    
}
