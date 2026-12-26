package br.com.gustavo.adega.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity                      
public class Vinho {

    @Id                      
    private int id;
    private String nome;
    private String tipo;
    private String safra;
    private double preco;

    public Vinho() {         
    }

    public Vinho(int id, String nome, String tipo, String safra, double preco) {
        this.id = id;
        this.nome = nome;
        this.tipo = tipo;
        this.safra = safra;
        this.preco = preco;
    }

    public int getId() {
        return id;
    }

    public String getNome() {
        return nome;
    }

    public String getTipo() {
        return tipo;
    }

    public String getSafra() {
        return safra;
    }

    public double getPreco() {
        return preco;
    }
}