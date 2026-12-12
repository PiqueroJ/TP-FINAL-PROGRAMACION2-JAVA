package com.Piquero.trabajofinalprog2.service;

import com.Piquero.trabajofinalprog2.modelos.Cliente;
import com.Piquero.trabajofinalprog2.modelos.Herramienta;
import com.Piquero.trabajofinalprog2.modelos.ItemPrestamo;
import com.Piquero.trabajofinalprog2.modelos.Prestamo;
import com.Piquero.trabajofinalprog2.repository.ClienteRepository;
import com.Piquero.trabajofinalprog2.repository.HerramientaRepository;
import com.Piquero.trabajofinalprog2.repository.PrestamoRepository;
import com.Piquero.trabajofinalprog2.utilidades.EstadoHerramientas;
import com.Piquero.trabajofinalprog2.utilidades.EstadoPrestamo;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class PrestamoService {
    
    private final ClienteRepository clienteRepository;
    private final PrestamoRepository prestamoRepository;
    private final HerramientaRepository herramientaRepository;

    public PrestamoService(ClienteRepository clienteRepository, PrestamoRepository prestamoRepository, HerramientaRepository herramientaRepository) {
        this.clienteRepository = clienteRepository;
        this.prestamoRepository = prestamoRepository;
        this.herramientaRepository = herramientaRepository;
    }


@Transactional 
public Prestamo registrarPrestamo(Prestamo prestamo){
    if (prestamo.getCliente() == null || prestamo.getCliente().getId() == null) {
        throw new IllegalArgumentException("Debe seleccionar un cliente");
    }
    
    Integer clienteId = prestamo.getCliente().getId();
    Cliente cliente = clienteRepository.findById(clienteId)
            .orElseThrow(() -> new IllegalArgumentException(
                    "No existe el cliente con ID " + clienteId));
    
    prestamo.setCliente(cliente);
    
    cliente.setCantidadPrestamos(cliente.getCantidadPrestamos() + 1);
    
    if (prestamo.getFechaPrestamo() == null) {
        prestamo.setFechaPrestamo(LocalDate.now());
    }
    if (prestamo.getCantidadDias() == null || prestamo.getCantidadDias() < 1) {
        throw new IllegalArgumentException("La cantidad de días debe ser al menos 1");
    }
    if (prestamo.getItems() == null || prestamo.getItems().isEmpty()) {
        throw new IllegalArgumentException("El préstamo debe incluir al menos una herramienta");
    }
    
    BigDecimal totalPorDia = BigDecimal.ZERO;
    Set<Integer> yaAgregadas = new HashSet<>();
    
    for (ItemPrestamo item : prestamo.getItems()) {
        if (item.getHerramienta() == null || item.getHerramienta().getId() == null) {
            throw new IllegalArgumentException("Hay un ítem sin herramienta");
        }
        Integer herramientaId = item.getHerramienta().getId();

        if (!yaAgregadas.add(herramientaId)) {
            throw new IllegalArgumentException("La herramienta con ID " + herramientaId
                    + " está repetida; sumá las cantidades en un solo ítem");
        }
        if (item.getCantidad() < 1) {
            throw new IllegalArgumentException("La cantidad debe ser al menos 1");
        }

        Herramienta herramienta = herramientaRepository.findById(herramientaId)
                .orElseThrow(() -> new IllegalArgumentException(
                        "No existe la herramienta con ID " + herramientaId));

        if (item.getCantidad() > herramienta.getCantidadDisponible()) {
            throw new IllegalArgumentException("Stock insuficiente de "
                    + herramienta.getNombre() + ": disponibles " + herramienta.getCantidadDisponible());
        }
        if(herramienta.getEstado() != EstadoHerramientas.DISPONIBLE){
            throw new IllegalArgumentException("La herramienta esta de baja");
        }
        if(item.getCantidad() == herramienta.getCantidadDisponible()){
            herramienta.setEstado(EstadoHerramientas.DE_BAJA);
        }

        item.setPrestamo(prestamo);                         // vínculo hacia el préstamo
        item.setHerramienta(herramienta);                   // la real, no la del formulario
        item.setPrecioPorDia(herramienta.getPrecioDia());   // copia del precio actual
        herramienta.setCantidadDisponible(herramienta.getCantidadDisponible() - item.getCantidad());
        herramienta.setCantidadPrestada(herramienta.getCantidadPrestada() + item.getCantidad());
        herramienta.setCantidadPrestamos(herramienta.getCantidadPrestamos() + 1);

        totalPorDia = totalPorDia.add(
        herramienta.getPrecioDia().multiply(BigDecimal.valueOf(item.getCantidad())));
    }
    
    //calculo de fecha
    prestamo.setFechaPrevista(prestamo.getFechaPrestamo().plusDays(prestamo.getCantidadDias()));
    //calculo de precio
    prestamo.setImporteTotal(totalPorDia.multiply(BigDecimal.valueOf(prestamo.getCantidadDias())));
    
    prestamo.setEstado(EstadoPrestamo.ACTIVO);
    prestamo.setFechaReal(null);
    return prestamoRepository.save(prestamo);
      
}

@Transactional 
public Prestamo devolverPrestamo(Integer prestamoId){
    
     Prestamo prestamo = prestamoRepository.findById(prestamoId)
            .orElseThrow(() -> new IllegalArgumentException(
                    "No existe el préstamo con ID " + prestamoId));

    // Solo se pueden devolver préstamos abiertos
    if (prestamo.getEstado() == EstadoPrestamo.DEVUELTO) {
        throw new IllegalArgumentException("El préstamo ya está cerrado");
    }
    
    for (ItemPrestamo item : prestamo.getItems()){
        Herramienta herramienta = item.getHerramienta();
        if(herramienta.getCantidadDisponible() == 0){
            herramienta.setEstado(EstadoHerramientas.DISPONIBLE);
        }
        herramienta.setCantidadDisponible(herramienta.getCantidadDisponible() + item.getCantidad());
        herramienta.setCantidadPrestada(herramienta.getCantidadPrestada() - item.getCantidad());
    }
    
    // Cierre
    LocalDate hoy = LocalDate.now();
    prestamo.setFechaReal(hoy);
    prestamo.setEstado(EstadoPrestamo.DEVUELTO);
    
    return prestamoRepository.save(prestamo);
}

@Transactional(readOnly = true)
    public List<Prestamo> listar() {
        return prestamoRepository.findAll();
    }
    
 @Transactional(readOnly = true)
    public List<Prestamo> listarActivos() {
        return prestamoRepository.findByEstado(EstadoPrestamo.ACTIVO);
    }
    
 @Transactional(readOnly = true)
    public List<Prestamo> listarDevueltos() {
        return prestamoRepository.findByEstado(EstadoPrestamo.DEVUELTO);
    }
    
    @Transactional(readOnly = true)
    public List<Prestamo> listarPorImporte() {
        return prestamoRepository.findAllByOrderByImporteTotalDesc();
    }
}
