package com.biblioteca.controller;

import com.biblioteca.model.Emprestimo;
import com.biblioteca.service.EmprestimoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

@Controller
public class EmprestimoController {

    @Autowired
    private EmprestimoService emprestimoService;

    @GetMapping("/emprestimos")
    public String listarEmprestimos(Model model) {
        List<Emprestimo> emprestimos = emprestimoService.listarEmprestimosAtivos();
        model.addAttribute("emprestimos", emprestimos);
        return "emprestimos";
    }

    @PostMapping("/emprestimos/registrar")
    public String registrarEmprestimo(@RequestParam Long livroId, @RequestParam String usuario) {
        emprestimoService.registrarEmprestimo(livroId, usuario);
        return "redirect:/emprestimos";
    }

    @PostMapping("/emprestimos/devolver")
    public String devolverEmprestimo(@RequestParam Long emprestimoId) {
        emprestimoService.devolverEmprestimo(emprestimoId);
        return "redirect:/emprestimos";
    }

    @Autowired
private UsuarioService usuarioService;


    @GetMapping("/novo")
    public String novoEmprestimo(Model model) {
        model.addAttribute("emprestimo", new Emprestimo());
        model.addAttribute("usuarios", usuarioService.listarTodos());
        
        return "emprestimo-form";
    }
}