package org.model;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.ListResourceBundle;

public class ContratoLocacao {
    private long id;
    private Date dataContrato;
    private float valorCalcao;
    private ContratoEnum status;
    private float valorTotal;
    private Cliente cliente;
    private List<Locacao> listalocacao;

    public ContratoLocacao(){
        this.id = 0;
        this.dataContrato = new Date();
        this.valorCalcao = 0;
        this.status = ContratoEnum.EM_ANDAMENTO;
        this.valorTotal = 1200;
        this.cliente = new Cliente();
        this.listalocacao = new ArrayList<>();
    }
    public ContratoLocacao(long id, Date dataContrato, float valorCalcao, ContratoEnum status, float valorTotal, Cliente cliente, List<Locacao> listalocacao) {
        this.id = id;
        this.dataContrato = dataContrato;
        this.valorCalcao = valorCalcao;
        this.status = status;
        this.valorTotal = valorTotal;
        this.cliente = cliente;
        this.listalocacao = listalocacao;
    }

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public Date getDataContrato() {
        return dataContrato;
    }

    public void setDataContrato(Date dataContrato) {
        this.dataContrato = dataContrato;
    }

    public float getValorCalcao() {
        return valorCalcao;
    }

    public void setValorCalcao(float valorCalcao) {
        this.valorCalcao = valorCalcao;
    }

    public ContratoEnum getStatus() {
        return status;
    }

    public void setStatus(ContratoEnum status) {
        this.status = status;
    }

    public float getValorTotal() {
        return valorTotal;
    }

    public void setValorTotal(float valorTotal) {
        this.valorTotal = valorTotal;
    }

    public Cliente getCliente() {
        return cliente;
    }

    public void setCliente(Cliente cliente) {
        this.cliente = cliente;
    }

    public List<Locacao> getListalocacao() {
        return listalocacao;
    }

    public void setListalocacao(List<Locacao> listalocacao) {
        this.listalocacao = listalocacao;
    }
}
