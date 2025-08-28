package org.model;

import java.util.Date;
import java.util.List;

public class Manutencao {
    private long id;
    private String nome;
    private Date data;
    private float custo;

    public Manutencao(){
        this.id = 0;
        this.nome = "";
        this.data = new Date();
        this.custo = 0;
    }

    public Manutencao(long id, String nome, Date data, float custo){
        this.id = id;
        this.nome = nome;
        this.data = data;
        this.custo = custo;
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

    public Date getData() {
        return data;
    }

    public void setData(Date data) {
        this.data = data;
    }

    public float getCusto() {
        return custo;
    }

    public void setCusto(float custo) {
        this.custo = custo;
    }
}
