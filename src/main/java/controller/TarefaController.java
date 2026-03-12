package com.exemplo.tarefas.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.ui.Model;

@Controller
public class TarefaController {

    @GetMapping("/tarefas")
    public String listar(@RequestParam(required = false) String filtro, Model model) {

        int total = 10;
        int pendentes = 6;
        int concluidas = 4;

        model.addAttribute("filtro", filtro);
        model.addAttribute("total", total);
        model.addAttribute("pendentes", pendentes);
        model.addAttribute("concluidas", concluidas);

        return "lista";
    }

}