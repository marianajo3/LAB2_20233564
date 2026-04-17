package com.example.lab2_20233564.controller;
import com.example.lab2_20233564.entity.Mascota;
import com.example.lab2_20233564.repository.MascotaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ModelAttribute;

import java.util.Optional;

@Controller
@RequestMapping("/mascota")
public class MascotaController {
    @Autowired
    private MascotaRepository mascotaRepository;

    @GetMapping("/lista")
    public String listaMascotas(Model model) {
        model.addAttribute("listaMascotas", mascotaRepository.findAllByOrderByNombreAsc());
        return "mascota/lista";
    }

    @GetMapping("/nuevo")
    public String nuevaMascota(Model model) {
        model.addAttribute("mascota", new Mascota());
        return "mascota/nuevo";
    }

    @GetMapping("/editar")
    public String editarMascota(@RequestParam("id") Integer id, Model model) {
        Optional<Mascota> mascotaOpt = mascotaRepository.findById(id);

        if (mascotaOpt.isPresent()) {
            model.addAttribute("mascota", mascotaOpt.get());
            return "mascota/editar";
        }

        return "redirect:/mascota/lista";
    }

    @PostMapping("/guardar")
    public String guardarMascota(@ModelAttribute("mascota") Mascota mascota) {
        mascotaRepository.save(mascota);
        return "redirect:/mascota/lista";
    }

    @GetMapping("/borrar")
    public String borrarMascota(@RequestParam("id") Integer id) {
        mascotaRepository.deleteById(id);
        return "redirect:/mascota/lista";
    }
    
}


