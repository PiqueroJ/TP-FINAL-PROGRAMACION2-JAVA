package com.Piquero.trabajofinalprog2.service;

import com.Piquero.trabajofinalprog2.modelos.Cliente;
import com.Piquero.trabajofinalprog2.repository.ClienteRepository;
import java.util.List;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class ClienteService {
    
    private final ClienteRepository clienteRepository;
    
     public ClienteService(ClienteRepository clienteRepository) {
        this.clienteRepository = clienteRepository;
    }
     
    @Transactional 
    public Cliente registrar(Cliente cliente) {
          
      if(clienteRepository.existsByCuil(cliente.getCuil())) {
            throw new IllegalArgumentException("Ya existe un cliente con ese CUIL");
        }
        if (clienteRepository.existsByEmail(cliente.getEmail())) {
            throw new IllegalArgumentException("Ya existe un cliente con ese email");
        }

       return clienteRepository.save(cliente);
    }
     
    @Transactional(readOnly = true)
    public List<Cliente> listar() {
        return clienteRepository.findAll();
    }
    
    @Transactional(readOnly = true)
    public Cliente buscarPorId(Integer id){
        return clienteRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException(
                        "No existe el cliente con el ID " + id));
    }
    
    @Transactional
    public Cliente modificar(Integer id, Cliente datos) {
        Cliente existente = buscarPorId(id);
        existente.setNombre(datos.getNombre());
        existente.setApellido(datos.getApellido());
        existente.setRazonSocial(datos.getRazonSocial());
        existente.setCuil(datos.getCuil());
        existente.setTelefono(datos.getTelefono());
        existente.setEmail(datos.getEmail());
        existente.setDireccion(datos.getDireccion());
        existente.setTipoCliente(datos.getTipoCliente());
        return clienteRepository.save(existente);
    }
    
    @Transactional(readOnly = true)
    public void eliminarPorId(Integer id){
       clienteRepository.delete(buscarPorId(id));
    }
 
}
