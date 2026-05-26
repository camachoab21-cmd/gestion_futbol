package com.gestionequipos.app.ia.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import com.gestionequipos.app.ia.repository.AsociacionRepository;
import com.gestionequipos.app.ia.repository.ClubRepository;
import com.gestionequipos.app.ia.repository.CompeticionRepository;
import com.gestionequipos.app.ia.repository.EntrenadorRepository;
import com.gestionequipos.app.ia.repository.JugadorRepository;

@Controller
public class HomeController {

    private final AsociacionRepository asociacionRepository;
    private final ClubRepository clubRepository;
    private final CompeticionRepository competicionRepository;
    private final EntrenadorRepository entrenadorRepository;
    private final JugadorRepository jugadorRepository;

    public HomeController(
            AsociacionRepository asociacionRepository,
            ClubRepository clubRepository,
            CompeticionRepository competicionRepository,
            EntrenadorRepository entrenadorRepository,
            JugadorRepository jugadorRepository) {

        this.asociacionRepository = asociacionRepository;
        this.clubRepository = clubRepository;
        this.competicionRepository = competicionRepository;
        this.entrenadorRepository = entrenadorRepository;
        this.jugadorRepository = jugadorRepository;
    }

    @GetMapping("/")
    public String inicio(Model model) {
        long totalAsociaciones = asociacionRepository.count();
        long totalClubes = clubRepository.count();
        long totalCompeticiones = competicionRepository.count();
        long totalEntrenadores = entrenadorRepository.count();
        long totalJugadores = jugadorRepository.count();

        long totalRegistros = totalAsociaciones
                + totalClubes
                + totalCompeticiones
                + totalEntrenadores
                + totalJugadores;

        model.addAttribute("totalAsociaciones", totalAsociaciones);
        model.addAttribute("totalClubes", totalClubes);
        model.addAttribute("totalCompeticiones", totalCompeticiones);
        model.addAttribute("totalEntrenadores", totalEntrenadores);
        model.addAttribute("totalJugadores", totalJugadores);
        model.addAttribute("totalRegistros", totalRegistros);

        return "index";
    }
}