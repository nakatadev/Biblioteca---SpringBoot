package com.biblioteca.controller;

import com.biblioteca.model.Livro;
import com.biblioteca.service.LivroService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/livros")
public class LivroController {

    @Autowired
    private LivroService livroService;

    @GetMapping
    public String listarLivros(Model model) {
        List<Livro> livros = livroService.listarTodos();
        model.addAttribute("livros", livros);
        return "livros";
    }

    @GetMapping("/novo")
    public String mostrarFormularioCadastro(Model model) {
        model.addAttribute("livro", new Livro());
        return "livros";
    }

    @PostMapping
    public String cadastrarLivro(@ModelAttribute Livro livro) {
        livroService.cadastrar(livro);
        return "redirect:/livros";
    }

    @GetMapping("/editar/{id}")
    public String mostrarFormularioEdicao(@PathVariable Long id, Model model) {
        Livro livro = livroService.encontrarPorId(id);
        model.addAttribute("livro", livro);
        return "livros";
    }

    @PostMapping("/editar/{id}")
    public String editarLivro(@PathVariable Long id, @ModelAttribute Livro livro) {
        livro.setId(id);
        livroService.editar(livro);
        return "redirect:/livros";
    }

    @GetMapping("/excluir/{id}")
    public String excluirLivro(@PathVariable Long id) {
        livroService.excluir(id);
        return "redirect:/livros";
    }
}