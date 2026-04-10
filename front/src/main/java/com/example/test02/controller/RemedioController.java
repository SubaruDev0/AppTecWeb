package com.example.test02.controller;

import com.example.test02.entity.RemedioEntity;
import com.example.test02.interfaces.IRemedioService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/crud/remedio")
public class RemedioController {

    @Autowired
    private IRemedioService remedioService;

    @GetMapping
    public String index(Model model) {
        List<RemedioEntity> listado = remedioService.findAll();
        model.addAttribute("titulo", "Mantenedor Remedio");
        model.addAttribute("remedios", listado);
        return "indexremedio";
    }

    @GetMapping("/nuevo")
    public String nuevo(Model model) {
        model.addAttribute("titulo", "Nuevo Remedio");
        model.addAttribute("remedio", new RemedioEntity());
        return "remedio-form";
    }

    @PostMapping("/guardar")
    public String guardar(@ModelAttribute RemedioEntity remedio) {
        remedioService.save(remedio);
        return "redirect:/crud/remedio";
    }

    @GetMapping("/editar/{id}")
    public String editar(@PathVariable Long id, Model model) {
        RemedioEntity remedio = remedioService.findById(id);
        model.addAttribute("titulo", "Editar Remedio");
        model.addAttribute("remedio", remedio);
        return "remedio-form";
    }

    @GetMapping("/eliminar/{id}")
    public String eliminar(@PathVariable Long id) {
        remedioService.deleteById(id);
        return "redirect:/crud/remedio";
    }
}
