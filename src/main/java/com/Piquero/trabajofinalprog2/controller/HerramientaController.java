package com.Piquero.trabajofinalprog2.controller;

import com.Piquero.trabajofinalprog2.modelos.Herramienta;
import com.Piquero.trabajofinalprog2.service.HerramientaService;
import com.Piquero.trabajofinalprog2.utilidades.CategoriaHerramienta;
import com.Piquero.trabajofinalprog2.utilidades.EstadoHerramientas;
import jakarta.validation.Valid;
import org.springframework.dao.DataIntegrityViolationException;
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
@RequestMapping("/herramientas")
public class HerramientaController {
    
    private final HerramientaService herramientaService;

    public HerramientaController(HerramientaService herramientaService) {
        this.herramientaService = herramientaService;
    }
    
     @GetMapping
    public String inicio(Model model){
        return "herramientas/menuHerramientas";
    }
    
    @GetMapping("/listaHerramientas")
    public String listar(Model model){
        model.addAttribute(
                "herramientas",
                herramientaService.listar()
        );
        return "herramientas/listaHerramientas";
    }
    
    @GetMapping("/listaStock")
    public String listarStock(Model model){
        model.addAttribute(
                "herramientas",
                herramientaService.listarStock()
        );
        return "herramientas/listaStock";
    }
    

     @GetMapping("/nuevo")
    public String nuevo(Model model) {
        model.addAttribute("herramienta", new Herramienta());
        return "herramientas/formHerramientas";
    }
    
    @GetMapping("/{id}/editar")
    public String editar(@PathVariable Integer id, Model model) {
        model.addAttribute("herramienta", herramientaService.buscarPorId(id));
        return "herramientas/formHerramientas";
    }
    
    @PostMapping("/{id}/cambiar_estado")
    public String cambiarEstado(@PathVariable Integer id, RedirectAttributes redirect){
        herramientaService.cambiarEstado(id);
        return "redirect:/herramientas/listaHerramientas";
    }
    
    @PostMapping("/guardar")
    public String guardar(@Valid @ModelAttribute Herramienta herramienta,
                          BindingResult result,
                          RedirectAttributes redirect){
        
        if(result.hasErrors()){
            return "herramientas/formHerramientas";
        }
        try{
            if(herramienta.getId() == null){
                herramientaService.registrar(herramienta);
            }else{
                herramientaService.modificar(herramienta.getId(), herramienta);
            }
        }catch (IllegalArgumentException e) {
            result.reject("error", e.getMessage()); 
            return "herramientas/formHerramientas";
        }
        redirect.addFlashAttribute("mensaje", "Herramienta guardada correctamente");
        return "redirect:/herramientas";
    }
    
    @PostMapping("/{id}/eliminar")
    public String eliminar(@PathVariable Integer id, RedirectAttributes redirect) {
        try {
            herramientaService.eliminarPorId(id);
            redirect.addFlashAttribute("mensaje", "Herramienta eliminada");
        }catch (IllegalArgumentException e) {
        redirect.addFlashAttribute("error", e.getMessage());
        }catch (DataIntegrityViolationException e) {
            redirect.addFlashAttribute("error",
                "No se puede eliminar: la herramienta tiene préstamos asociados");
        }
        return "redirect:/herramientas/listaHerramientas";
    }
    
    @ModelAttribute("categorias")
    public CategoriaHerramienta[] categorias() {
    return CategoriaHerramienta.values();
    }  

    @ModelAttribute("estados")
    public EstadoHerramientas[] estados() {
    return EstadoHerramientas.values();
    }
}
