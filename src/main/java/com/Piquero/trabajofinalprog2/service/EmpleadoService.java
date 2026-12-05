package com.Piquero.trabajofinalprog2.service;

import com.Piquero.trabajofinalprog2.modelos.Empleado;
import com.Piquero.trabajofinalprog2.repository.EmpleadoRepository;
import java.util.List;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;


@Service
public class EmpleadoService{
    
    private final EmpleadoRepository empleadoRepository;

    public EmpleadoService(EmpleadoRepository empleadoRepository) {
        this.empleadoRepository = empleadoRepository;
    }
    
   @Transactional 
    public Empleado registrar(Empleado cliente) {
          
      if(empleadoRepository.existsByCuil(cliente.getCuil())) {
            throw new IllegalArgumentException("Ya existe un empleado con ese CUIL");
        }
        if (empleadoRepository.existsByEmail(cliente.getEmail())) {
            throw new IllegalArgumentException("Ya existe un empleado con ese email");
        }

       return empleadoRepository.save(cliente);
    }
     
    @Transactional(readOnly = true)
    public List<Empleado> listar() {
        return empleadoRepository.findAll();
    }
    
    @Transactional(readOnly = true)
    public Empleado buscarPorId(Integer id){
        return empleadoRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException(
                        "No existe empleado con el ID " + id));
    }
    
    @Transactional
    public Empleado modificar(Integer id, Empleado datos) {
        Empleado existente = buscarPorId(id);
        existente.setNombre(datos.getNombre());
        existente.setApellido(datos.getApellido());
        existente.setCuil(datos.getCuil());
        existente.setTelefono(datos.getTelefono());
        existente.setEmail(datos.getEmail());
        return empleadoRepository.save(existente);
    }
    
    @Transactional
    public void eliminarPorId(Integer id){
       empleadoRepository.delete(buscarPorId(id));
    }
}
