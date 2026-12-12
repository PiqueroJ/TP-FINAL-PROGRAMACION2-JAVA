package com.Piquero.trabajofinalprog2.controller;

import com.Piquero.trabajofinalprog2.service.ClienteService;
import com.Piquero.trabajofinalprog2.service.HerramientaService;
import com.Piquero.trabajofinalprog2.service.PrestamoService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/estadisticas")
public class EstadisticasController {
    
    private final ClienteService clienteService;
    private final HerramientaService herramientaService;
    private final PrestamoService prestamoService;

    public EstadisticasController(ClienteService clienteService, HerramientaService herramientaService, PrestamoService prestamoService) {
        this.clienteService = clienteService;
        this.herramientaService = herramientaService;
        this.prestamoService = prestamoService;
    }
    
    @GetMapping
    public String inicio(Model model){
        return "estadisticas/menuEstadisticas";
    }
    
    @GetMapping("/listaCliePrestamos")
    public String listarCliePorPrestamos(Model model){
        model.addAttribute(
                "clientes",
                clienteService.listarPorPrestamos()
        );
        return "estadisticas/listaCliePrestamos";
    }
    
    @GetMapping("/listaHerPrestamos")
    public String listarHerPorPrestamos(Model model){
        model.addAttribute(
                "herramientas",
                herramientaService.listarPorPrestamos()
        );
        return "estadisticas/listaHerPrestamos";
    }
    
        @GetMapping("/listaPresImporte")
    public String listaImporte(Model model){
        model.addAttribute(
                "prestamos",
                prestamoService.listarPorImporte()
        );
        return "estadisticas/listaPresImporte";
    }
   
    
}
