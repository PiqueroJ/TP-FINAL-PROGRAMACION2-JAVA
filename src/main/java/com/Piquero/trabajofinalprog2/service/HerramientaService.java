package com.Piquero.trabajofinalprog2.service;

import com.Piquero.trabajofinalprog2.modelos.Herramienta;
import com.Piquero.trabajofinalprog2.repository.HerramientaRepository;
import com.Piquero.trabajofinalprog2.utilidades.EstadoHerramientas;
import java.util.List;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class HerramientaService {
    
    private final HerramientaRepository herramientaRepository;

    public HerramientaService(HerramientaRepository herramientaRepository) {
        this.herramientaRepository = herramientaRepository;
    }
    
    
    @Transactional 
    public Herramienta registrar(Herramienta herramienta){
    
        herramienta.setEstado(EstadoHerramientas.Disponible);
        return herramientaRepository.save(herramienta);
    }
    
    @Transactional(readOnly = true)
    public List<Herramienta> listar() {
        return herramientaRepository.findAll();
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
        existente.setCantidad(datos.getCantidad());
        existente.setEstado(datos.getEstado());
        return herramientaRepository.save(existente);
    }
    
    @Transactional
    public void eliminarPorId(Integer id){
        herramientaRepository.delete(buscarPorId(id));
    }
    
    
    
}
