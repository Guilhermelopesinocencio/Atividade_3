package org.model;

import java.util.ArrayList;
import java.util.List;

public class Cinema {
    private String nome;
    private String endereco;
    private List<Sala> salas;
    private List<Filme> filmes;

    public Cinema() {
        this.nome = "";
        this.endereco = "";
        this.salas = new ArrayList<>();
        this.filmes = new ArrayList<>();
    }

    public Cinema(String nome, String endereco) {
        this.nome = nome;
        this.endereco = endereco;
        this.salas = new ArrayList<>();
        this.filmes = new ArrayList<>();
    }

    // Getters e Setters
    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }
    public String getEndereco() { return endereco; }
    public void setEndereco(String endereco) { this.endereco = endereco; }
    public List<Sala> getSalas() { return salas; }
    public List<Filme> getFilmes() { return filmes; }


    @Override
    public String toString() {
        return "Cinema: " + nome + "\nEndereço: " + endereco;
    }

}
