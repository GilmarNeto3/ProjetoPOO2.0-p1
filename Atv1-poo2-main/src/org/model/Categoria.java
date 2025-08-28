package org.model;

import java.util.ArrayList;
import java.util.List;

public class Categoria {
    private long id;
    private String nome;
    private float valorLocacao;
    private List<Modelo> listaModelo;

    public Categoria (){
        this.id = 0;
        this.nome = "SUV";
        this.valorLocacao = 350;
        this.listaModelo = new ArrayList<>();
    }

    public Categoria(int id, String nome, float valorLocacao, List<Modelo> listaModelo) {
        this.id = id;
        this.nome = nome;
        this.valorLocacao = valorLocacao;
        this.listaModelo = listaModelo;
    }

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public float getValorLocacao() {
        return valorLocacao;
    }

    public void setValorLocacao(float valorLocacao) {
        this.valorLocacao = valorLocacao;
    }

    public List<Modelo> getListaModelo() {
        return listaModelo;
    }

    public void setListaModelo(List<Modelo> listaModelo) {
        this.listaModelo = listaModelo;
    }
}
