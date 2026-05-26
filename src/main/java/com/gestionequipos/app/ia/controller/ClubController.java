package com.gestionequipos.app.ia.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import com.gestionequipos.app.ia.model.Club;
import com.gestionequipos.app.ia.repository.AsociacionRepository;
import com.gestionequipos.app.ia.repository.ClubRepository;
import com.gestionequipos.app.ia.repository.CompeticionRepository;
import com.gestionequipos.app.ia.repository.EntrenadorRepository;
import com.gestionequipos.app.ia.repository.JugadorRepository;

import jakarta.validation.Valid;

@Controller
@RequestMapping("/clubes")
public class ClubController {

    private final ClubRepository clubRepository;
    private final EntrenadorRepository entrenadorRepository;
    private final JugadorRepository jugadorRepository;
    private final AsociacionRepository asociacionRepository;
    private final CompeticionRepository competicionRepository;

    public ClubController(
            ClubRepository clubRepository,
            EntrenadorRepository entrenadorRepository,
            JugadorRepository jugadorRepository,
            AsociacionRepository asociacionRepository,
            CompeticionRepository competicionRepository) {

        this.clubRepository = clubRepository;
        this.entrenadorRepository = entrenadorRepository;
        this.jugadorRepository = jugadorRepository;
        this.asociacionRepository = asociacionRepository;
        this.competicionRepository = competicionRepository;
    }

    @GetMapping
    public String listar(Model model) {
        model.addAttribute("clubes", clubRepository.findAll());
        return "clubes/listar";
    }

    @GetMapping("/nuevo")
    public String nuevo(Model model) {
        model.addAttribute("club", new Club());
        cargarDatosFormulario(model);
        return "clubes/formulario";
    }

    @PostMapping("/guardar")
    public String guardar(@Valid @ModelAttribute Club club, BindingResult result, Model model) {
        if (result.hasErrors()) {
            cargarDatosFormulario(model);
            return "clubes/formulario";
        }

        clubRepository.save(club);
        return "redirect:/clubes";
    }

    @GetMapping("/editar/{id}")
    public String editar(@PathVariable Long id, Model model) {
        Club club = clubRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Club no encontrado: " + id));

        model.addAttribute("club", club);
        cargarDatosFormulario(model);
        return "clubes/formulario";
    }

    @GetMapping("/eliminar/{id}")
    public String eliminar(@PathVariable Long id) {
        clubRepository.deleteById(id);
        return "redirect:/clubes";
    }

    private void cargarDatosFormulario(Model model) {
        model.addAttribute("entrenadores", entrenadorRepository.findAll());
        model.addAttribute("jugadores", jugadorRepository.findAll());
        model.addAttribute("asociaciones", asociacionRepository.findAll());
        model.addAttribute("competiciones", competicionRepository.findAll());
    }
}