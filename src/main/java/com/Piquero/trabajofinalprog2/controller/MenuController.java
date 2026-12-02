package com.Piquero.trabajofinalprog2.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/inicial")
public class MenuController {
    
    
    @GetMapping
    public String inicio(Model model){
        return "inicial/menuInicial";
    }
    
    
}
