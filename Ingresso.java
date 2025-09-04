package org.model;

public class Ingresso {

    private String tipo; // "inteira" ou "meia"
    private Sessao sessao;
    private Cliente cliente;

    public Ingresso(String tipo, Sessao sessao, Cliente cliente) {
        this.tipo = tipo;
        this.sessao = sessao;
        this.cliente = cliente;
    }

    // Getters e Setters
    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public Sessao getSessao() {
        return sessao;
    }

    public void setSessao(Sessao sessao) {
        this.sessao = sessao;
    }

    public Cliente getCliente() {
        return cliente;
    }

    public void setCliente(Cliente cliente) {
        this.cliente = cliente;
    }

    @Override
    public String toString() {
        return "Ingresso\nCliente: " + cliente +
                "\nSessão: " + sessao +
                "\nTipo: " + tipo;
    }

}
