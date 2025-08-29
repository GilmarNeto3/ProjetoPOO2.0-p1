package org.model;

public class Contato {
    private long id;
    private String email;
    private String telefone;
    private String celular;

    public Contato(){
        this.id = 0;
        this.email = "gilmarneto@gmail.com";
        this.telefone = "3553-2714";
        this.celular = "62 97070-9090";

    }
    public Contato(long id, String email, String telefone, String celular) {
        this.id = id;
        this.email = email;
        this.telefone = telefone;
        this.celular = celular;
    }

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getTelefone() {
        return telefone;
    }

    public void setTelefone(String telefone) {
        this.telefone = telefone;
    }

    public String getCelular() {
        return celular;
    }

    public void setCelular(String celular) {
        this.celular = celular;
    }
}
