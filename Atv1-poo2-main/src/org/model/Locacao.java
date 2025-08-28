package org.model;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class Locacao {
    private long id;
    private Date dataRetirada;
    private Date dataLocacao;
    private float valorLocacao;
    private List<Ocorrencia> listaOcorrencias;
    private Veiculo veiculo;

    public Locacao(){
        this.id = 0;
        this.dataRetirada = new Date();
        this.dataLocacao = new Date();
        this.valorLocacao = 0;
        this.listaOcorrencias = new ArrayList<>();
        this.veiculo = new Veiculo();
    }
    public Locacao(long id, Date dataRetirada, Date dataLocacao, float valorLocacao, List<Ocorrencia> listaOcorrencias, Veiculo veiculo) {
        this.id = id;
        this.dataRetirada = dataRetirada;
        this.dataLocacao = dataLocacao;
        this.valorLocacao = valorLocacao;
        this.listaOcorrencias = listaOcorrencias;
        this.veiculo = veiculo;
    }

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public Date getDataRetirada() {
        return dataRetirada;
    }

    public void setDataRetirada(Date dataRetirada) {
        this.dataRetirada = dataRetirada;
    }

    public Date getDataLocacao() {
        return dataLocacao;
    }

    public void setDataLocacao(Date dataLocacao) {
        this.dataLocacao = dataLocacao;
    }

    public float getValorLocacao() {
        return valorLocacao;
    }

    public void setValorLocacao(float valorLocacao) {
        this.valorLocacao = valorLocacao;
    }

    public List<Ocorrencia> getListaOcorrencias() {
        return listaOcorrencias;
    }

    public void setListaOcorrencias(List<Ocorrencia> listaOcorrencias) {
        this.listaOcorrencias = listaOcorrencias;
    }

    public Veiculo getVeiculo() {
        return veiculo;
    }

    public void setVeiculo(Veiculo veiculo) {
        this.veiculo = veiculo;
    }
}
