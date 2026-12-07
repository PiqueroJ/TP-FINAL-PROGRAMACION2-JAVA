package com.Piquero.trabajofinalprog2.controller;

import com.Piquero.trabajofinalprog2.modelos.Empleado;
import com.Piquero.trabajofinalprog2.service.EmpleadoService;
import com.Piquero.trabajofinalprog2.utilidades.Rol;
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
@RequestMapping("/empleados")
public class EmpleadoController {
    
    private final EmpleadoService empleadoService;

    public EmpleadoController(EmpleadoService empleadoService) {
        this.empleadoService = empleadoService;
    }
    
    @GetMapping
    public String inicio(Model model){
        return "empleados/menuEmpleados";
    }
                       
    @GetMapping("/listaEmpleados")
    public String listar(Model model){
        model.addAttribute(
                "empleados",
                empleadoService.listar()
        );
        return "empleados/listaEmpleados";
    }
    
     @GetMapping("/nuevo")
    public String nuevo(Model model) {
        model.addAttribute("empleado", new Empleado());
        return "empleados/formEmpleados";
    }
    
    @GetMapping("/{id}/editar")
    public String editar(@PathVariable Integer id, Model model) {
        model.addAttribute("empleado", empleadoService.buscarPorId(id));
        return "empleados/formEmpleados";
    }
    
    @PostMapping("/guardar")
    public String guardar(@Valid @ModelAttribute Empleado empleado,
                          BindingResult result,
                          RedirectAttributes redirect) {
        if (result.hasErrors()) {
            return "empleados/formEmpleados";
        }
        try {
            if (empleado.getIdEmpleado() == null) {
                empleadoService.registrar(empleado);
            } else {
                empleadoService.modificar(empleado.getIdEmpleado(), empleado);
            }
        } catch (IllegalArgumentException e) {
            result.reject("error", e.getMessage());   // error de negocio (duplicados)
            return "empleados/formEmpleados";
        }
        redirect.addFlashAttribute("mensaje", "Empleado guardado correctamente");
        return "redirect:/empleados";
    }

    @PostMapping("/{id}/eliminar")
    public String eliminar(@PathVariable Integer id, RedirectAttributes redirect) {
            empleadoService.eliminarPorId(id);
            redirect.addFlashAttribute("mensaje", "Empleado eliminado");
            return "redirect:/empleados/listaEmpleados";
    }
    
    @ModelAttribute("roles")
    public Rol[] roles() {
    return Rol.values();
    }
    
}
