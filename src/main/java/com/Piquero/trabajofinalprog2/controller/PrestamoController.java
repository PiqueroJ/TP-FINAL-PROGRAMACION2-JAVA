package com.Piquero.trabajofinalprog2.controller;

import com.Piquero.trabajofinalprog2.modelos.Cliente;
import com.Piquero.trabajofinalprog2.modelos.Herramienta;
import com.Piquero.trabajofinalprog2.modelos.ItemPrestamo;
import com.Piquero.trabajofinalprog2.modelos.Prestamo;
import com.Piquero.trabajofinalprog2.service.ClienteService;
import com.Piquero.trabajofinalprog2.service.HerramientaService;
import com.Piquero.trabajofinalprog2.service.PrestamoService;
import com.Piquero.trabajofinalprog2.utilidades.EstadoPrestamo;
import jakarta.validation.Valid;
import java.time.LocalDate;
import java.util.List;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/prestamos")
public class PrestamoController {
    
    private final PrestamoService prestamoService;
    private final ClienteService clienteService;
    private final HerramientaService herramientaService;

    public PrestamoController(PrestamoService prestamoService, ClienteService clienteService, HerramientaService herramientaService) {
        this.prestamoService = prestamoService;
        this.clienteService = clienteService;
        this.herramientaService = herramientaService;
    }

     @GetMapping
    public String inicio(Model model){
        return "prestamos/menuPrestamos";
    }
    
    @GetMapping("/listaPrestamosHistoricos")
    public String listarHistoricos(Model model){
        model.addAttribute(
                "prestamos",
                prestamoService.listar()
        );
        return "prestamos/listaPrestamosHistoricos";
    }
    
    @GetMapping("/listaPrestamosActivos")
    public String listarActivos(Model model){
        model.addAttribute(
                "prestamos",
                prestamoService.listarActivos()
        );
        return "prestamos/listaPrestamosActivos";
    }
    
    @GetMapping("/listaPrestamosDevueltos")
    public String listarDevueltos(Model model){
        model.addAttribute(
                "prestamos",
                prestamoService.listarDevueltos()
        );
        return "prestamos/listaPrestamosDevueltos";
    }
     
    @GetMapping("/nuevo")
    public String nuevo(Model model) {
    Prestamo prestamo = new Prestamo();
    prestamo.setFechaPrestamo(LocalDate.now());
    prepararFormulario(prestamo);
    model.addAttribute("prestamo", prestamo);
    return "prestamos/formPrestamos";
    }
    
    @PostMapping("/guardar")
    public String registrar(@Valid @ModelAttribute Prestamo prestamo,
                          BindingResult result,
                          RedirectAttributes redirect){
        
        prestamo.getItems().removeIf(i ->
            i.getHerramienta() == null || i.getHerramienta().getId() == null);

    if (!result.hasErrors()) {
        try {
            prestamoService.registrarPrestamo(prestamo);
            redirect.addFlashAttribute("mensaje", "Préstamo registrado correctamente");
            return "redirect:/prestamos";
        } catch (IllegalArgumentException e) {
            result.reject("error", e.getMessage());
        }
    }

    prepararFormulario(prestamo);
    return "prestamos/formPrestamos";
    }
    
    @PostMapping("/{id}/devolver")
    public String devolver(@PathVariable Integer id, RedirectAttributes redirect) {
    try {
        prestamoService.devolverPrestamo(id);
        redirect.addFlashAttribute("mensaje", "Préstamo devuelto correctamente");
    } catch (IllegalArgumentException e) {
        redirect.addFlashAttribute("error", e.getMessage());
    }
    return "redirect:/prestamos/listaPrestamosActivos";
    }
    
    private void prepararFormulario(Prestamo prestamo) {
    if (prestamo.getCliente() == null) {
        prestamo.setCliente(new Cliente());
    }
    for (ItemPrestamo item : prestamo.getItems()) {
        if (item.getHerramienta() == null) {
            item.setHerramienta(new Herramienta());
        }
    }
    if (prestamo.getItems().isEmpty()) {
        ItemPrestamo item = new ItemPrestamo();
        item.setHerramienta(new Herramienta());
        prestamo.getItems().add(item);
    }
    }
    
    
    @ModelAttribute("clientes")
    public List<Cliente> clientes() {
    return clienteService.listar();
    }
    
    @ModelAttribute("herramientas")
    public List<Herramienta> herramientas() {
    return herramientaService.listar();
    }

    @ModelAttribute("estados")
    public EstadoPrestamo[] estados() {
    return EstadoPrestamo.values();
    }
}
    
