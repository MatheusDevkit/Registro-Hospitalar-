package br.com.hospital.controller;

import br.com.hospital.model.Paciente;
import br.com.hospital.repository.PacienteRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class PacienteController {

  @Autowired
    private PacienteRepository repository;

    @GetMapping("/")
    public String inicio() {
        return "redirect:/pacientes";
    }

    @GetMapping("/pacientes")
    public String listar(Model model) {
        model.addAttribute("listaPacientes", repository.findAll());
        model.addAttribute("novoPaciente", new Paciente());
        return "pacientes";
    }

    @PostMapping("/pacientes/salvar")
    public String salvar(@ModelAttribute Paciente paciente) {
        repository.save(paciente);
        return "redirect:/pacientes";
    }

    @GetMapping("/pacientes/remover/{id}")
    public String remover(@PathVariable int id) {
        repository.deleteById(id);
        return "redirect:/pacientes";
    }
}