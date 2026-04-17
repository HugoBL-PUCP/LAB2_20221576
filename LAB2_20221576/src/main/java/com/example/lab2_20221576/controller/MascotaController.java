package com.example.lab2_20221576.controller;

import com.example.lab2_20221576.entity.Mascota;
import com.example.lab2_20221576.repository.MascotaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.Date;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Controller
@RequestMapping("/mascota")
public class MascotaController {

    final MascotaRepository MascotaRepository;

    public MascotaController(MascotaRepository mascotaRepository) { this.MascotaRepository = mascotaRepository; }

    @GetMapping({"/lista"})
    public String listarMascota(Model model) {
        List<Mascota> lista = MascotaRepository.findByOptimizedSearch();
        model.addAttribute("lista", lista);
        return "mascota/lista";
    }

    @GetMapping("/edit")
    public String editarMascota(Model model,
                                      @RequestParam("id") int id) {

        Optional<Mascota> optMascota = MascotaRepository.findById(id);

        if (optMascota.isPresent()) {
            Mascota mascota = optMascota.get();
            model.addAttribute("mascota", mascota);
            return "mascota/edit";
        } else {
            return "redirect:/mascota/lista";
        }

    }

    @GetMapping("/delete")
    public String borrarMascota(Model model,
                                      @RequestParam("id") int id) {

        Optional<Mascota> optMascota = MascotaRepository.findById(id);

        if (optMascota.isPresent()) {
            MascotaRepository.deleteById(id);
        }
        return "redirect:/mascota/lista";

    }
}
