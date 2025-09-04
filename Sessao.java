package org.model;

import java.time.LocalDateTime;

public class Sessao {
    private LocalDateTime horario;
    private Filme filme;
    private Sala sala;

    public Sessao() {
        this.horario = LocalDateTime.now();
        this.filme = new Filme();
        this.sala = new Sala();
    }

    public Sessao(LocalDateTime horario, Filme filme, Sala sala) {
        this.horario = horario;
        this.filme = filme;
        this.sala = sala;
    }

    // Getters e Setters
    public LocalDateTime getHorario() { return horario; }
    public void setHorario(LocalDateTime horario) { this.horario = horario; }
    public Filme getFilme() { return filme; }
    public void setFilme(Filme filme) { this.filme = filme; }
    public Sala getSala() { return sala; }
    public void setSala(Sala sala) { this.sala = sala; }

    @Override
    public String toString() {
        return "Sessão: " + horario + "\n" + sala + "\n" + filme;
    }

}
