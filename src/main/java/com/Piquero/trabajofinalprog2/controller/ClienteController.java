package com.Piquero.trabajofinalprog2.controller;

import com.Piquero.trabajofinalprog2.modelos.Cliente;
import com.Piquero.trabajofinalprog2.service.ClienteService;
import com.Piquero.trabajofinalprog2.utilidades.TipoCliente;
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
@RequestMapping("/clientes")
public class ClienteController {
    
    private final ClienteService clienteService;

    public ClienteController(ClienteService clienteService) {
        this.clienteService = clienteService;
    }
    
    
    @GetMapping
    public String inicio(Model model){
        return "clientes/menuClientes";
    }
            
            
    @GetMapping("/lista")
    public String listar(Model model){
        model.addAttribute(
                "clientes",
                clienteService.listar()
        );
        return "clientes/listaClientes";
    }
    
     @GetMapping("/nuevo")
    public String nuevo(Model model) {
        model.addAttribute("cliente", new Cliente());
        return "clientes/formClientes";
    }
    
    @GetMapping("/{id}/editar")
    public String editar(@PathVariable Integer id, Model model) {
        model.addAttribute("cliente", clienteService.buscarPorId(id));
        return "clientes/formClientes";
    }
    
    @PostMapping("/guardar")
    public String guardar(@Valid @ModelAttribute Cliente cliente,
                          BindingResult result,
                          RedirectAttributes redirect) {
        if (result.hasErrors()) {
            return "clientes/formClientes";
        }
        try {
            if (cliente.getId() == null) {
                clienteService.registrar(cliente);
            } else {
                clienteService.modificar(cliente.getId(), cliente);
            }
        } catch (IllegalArgumentException e) {
            result.reject("error", e.getMessage());   // error de negocio (duplicados)
            return "clientes/formClientes";
        }
        redirect.addFlashAttribute("mensaje", "Cliente guardado correctamente");
        return "redirect:/clientes";
    }

    @PostMapping("/{id}/eliminar")
    public String eliminar(@PathVariable Integer id, RedirectAttributes redirect) {
        try {
            clienteService.eliminarPorId(id);
            redirect.addFlashAttribute("mensaje", "Cliente eliminado");
        }catch (IllegalArgumentException e) {
        redirect.addFlashAttribute("error", e.getMessage());}
        catch (DataIntegrityViolationException e) {
            redirect.addFlashAttribute("error",
                "No se puede eliminar: el cliente tiene préstamos asociados");
        }
        return "redirect:/clientes/listaClientes";
    }
    
    @ModelAttribute("tipos")
    public TipoCliente[] tipos(){
       return TipoCliente.values();
    }
    
}
