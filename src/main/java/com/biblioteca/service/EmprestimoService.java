package com.biblioteca.service;

import com.biblioteca.model.Emprestimo;
import com.biblioteca.repository.EmprestimoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EmprestimoService {

    @Autowired
    private EmprestimoRepository emprestimoRepository;

    public Emprestimo registrarEmprestimo(Emprestimo emprestimo) {
        return emprestimoRepository.save(emprestimo);
    }

    public void devolverEmprestimo(Long id) {
        emprestimoRepository.deleteById(id);
    }

    public List<Emprestimo> listarEmprestimosAtivos() {
        return emprestimoRepository.findAll();
    }
}