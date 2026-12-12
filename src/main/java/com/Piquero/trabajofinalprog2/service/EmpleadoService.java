package com.Piquero.trabajofinalprog2.service;

import com.Piquero.trabajofinalprog2.modelos.Empleado;
import com.Piquero.trabajofinalprog2.repository.EmpleadoRepository;
import com.Piquero.trabajofinalprog2.utilidades.Rol;
import java.util.List;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;


@Service
public class EmpleadoService{
    
    private final EmpleadoRepository empleadoRepository;
    private final PasswordEncoder passwordEncoder;

    public EmpleadoService(EmpleadoRepository empleadoRepository, PasswordEncoder passwordEncoder) {
        this.empleadoRepository = empleadoRepository;
        this.passwordEncoder = passwordEncoder;
    }

    
    
   @Transactional 
    public Empleado registrar(Empleado empleado) {
          
      if(empleadoRepository.existsByCuil(empleado.getCuil())) {
            throw new IllegalArgumentException("Ya existe un empleado con ese CUIL");
        }
        if (empleadoRepository.existsByEmail(empleado.getEmail())) {
            throw new IllegalArgumentException("Ya existe un empleado con ese email");
        }
        
        if (empleadoRepository.existsByUsername(empleado.getUsername())) {
        throw new IllegalArgumentException("Ya existe un empleado con ese usuario");
        }
        if (empleado.getPassword() == null || empleado.getPassword().length() < 6) {
        throw new IllegalArgumentException("La contraseña debe tener al menos 6 caracteres");
        }
        
       empleado.setRol(Rol.EMPLEADO);
       empleado.setPassword(passwordEncoder.encode(empleado.getPassword()));
       return empleadoRepository.save(empleado);
    }
     
    @Transactional(readOnly = true)
    public List<Empleado> listar() {
        return empleadoRepository.findByRol(Rol.EMPLEADO);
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
        existente.setUsername(datos.getUsername());
        existente.setRol(datos.getRol());
        return empleadoRepository.save(existente);
    }
    
    @Transactional
    public void eliminarPorId(Integer id){
       empleadoRepository.delete(buscarPorId(id));
    }
}
