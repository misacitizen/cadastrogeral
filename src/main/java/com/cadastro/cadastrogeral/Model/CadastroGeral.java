package com.cadastro.cadastrogeral.Model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class CadastroGeral {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)


    private long id;
    private String nomeProduto;
    private String descricaProduto;
    private int quantidadeProduto;

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public String getNomeProduto() {
        return nomeProduto;
    }

    public void setNomeProduto(String nomeProduto) {
        this.nomeProduto = nomeProduto;
    }

    public String getDescricaProduto() {
        return descricaProduto;
    }

    public void setDescricaProduto(String descricaProduto) {
        this.descricaProduto = descricaProduto;
    }

    public int getQuantidadeProduto() {
        return quantidadeProduto;
    }

    public void setQuantidadeProduto(int quantidadeProduto) {
        this.quantidadeProduto = quantidadeProduto;
    }
}
