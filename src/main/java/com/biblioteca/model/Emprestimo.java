package com.biblioteca.model;

import javax.persistence.*;
import java.time.LocalDate;

@Entity
public class Emprestimo {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "livro_id", nullable = false)
    private Livro livro;

    @ManyToOne
    private Usuario usuario;
    public Usuario getUsuario() { return usuario; }
    public void setUsuario(Usuario usuario) { this.usuario = usuario; }

    @ManyToOne
    @JoinColumn(name = "usuario_id", nullable = false)
    private Usuario usuario;

    private LocalDate dataRetirada;
    private LocalDate dataPrevistaDevolucao;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Livro getLivro() {
        return livro;
    }

    public void setLivro(Livro livro) {
        this.livro = livro;
    }

    public Usuario getUsuario() {
        return usuario;
    }

    public void setUsuario(Usuario usuario) {
        this.usuario = usuario;
    }

    public LocalDate getDataRetirada() {
        return dataRetirada;
    }

    public void setDataRetirada(LocalDate dataRetirada) {
        this.dataRetirada = dataRetirada;
    }

    public LocalDate getDataPrevistaDevolucao() {
        return dataPrevistaDevolucao;
    }

    public void setDataPrevistaDevolucao(LocalDate dataPrevistaDevolucao) {
        this.dataPrevistaDevolucao = dataPrevistaDevolucao;
    }

    @NotNull(message = "Data de retirada obrigatória")
    private LocalDate dataRetirada;
    @NotNull(message = "Data prevista para devolução obrigatória")
    @FutureOrPresent(message = "Data de devolução deve ser no futuro")
    private LocalDate dataPrevistaDevolucao;

    @NotNull(message = "Data de retirada obrigatória")
    private LocalDate dataRetirada;
    @NotNull(message = "Data prevista para devolução obrigatória")
    @Future(message = "Data de devolução deve ser posterior à retirada")
    private LocalDate dataPrevistaDevolucao;
}