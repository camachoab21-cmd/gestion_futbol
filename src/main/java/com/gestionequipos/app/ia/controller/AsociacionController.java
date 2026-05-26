package com.gestionequipos.app.ia.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import com.gestionequipos.app.ia.model.Asociacion;
import com.gestionequipos.app.ia.repository.AsociacionRepository;

import jakarta.validation.Valid;

@Controller
@RequestMapping("/asociaciones")
public class AsociacionController {

    private final AsociacionRepository asociacionRepository;

    public AsociacionController(AsociacionRepository asociacionRepository) {
        this.asociacionRepository = asociacionRepository;
    }

    @GetMapping
    public String listar(Model model) {
        model.addAttribute("asociaciones", asociacionRepository.findAll());
        return "asociaciones/listar";
    }

    @GetMapping("/nuevo")
    public String nuevo(Model model) {
        model.addAttribute("asociacion", new Asociacion());
        return "asociaciones/formulario";
    }

    @PostMapping("/guardar")
    public String guardar(@Valid @ModelAttribute Asociacion asociacion, BindingResult result) {
        if (result.hasErrors()) {
            return "asociaciones/formulario";
        }

        asociacionRepository.save(asociacion);
        return "redirect:/asociaciones";
    }

    @GetMapping("/editar/{id}")
    public String editar(@PathVariable Long id, Model model) {
        Asociacion asociacion = asociacionRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Asociacion no encontrada: " + id));

        model.addAttribute("asociacion", asociacion);
        return "asociaciones/formulario";
    }

    @GetMapping("/eliminar/{id}")
    public String eliminar(@PathVariable Long id) {
        asociacionRepository.deleteById(id);
        return "redirect:/asociaciones";
    }
}