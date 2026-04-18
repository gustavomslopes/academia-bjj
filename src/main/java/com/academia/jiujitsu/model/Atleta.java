package com.academia.jiujitsu.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.List;

@Entity
public class Atleta {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    private String nome;
    private String faixa;
    private double peso;
    private int idade;

    @OneToMany(cascade = CascadeType.ALL)
    private List<Treino> treinos = new ArrayList<>();
    public Atleta() {}
    public Atleta(int id, String nome, String faixa, double peso, int idade){
        setId(id);
        setNome(nome);
        setFaixa(faixa);
        setPeso(peso);
        setIdade(idade);
    }
    public void setId(int id){
        if(id>0)
            this.id = id;
    }
    public void setNome(String nome) {
        this.nome = nome;
    }
    public void setFaixa(String faixa) {
        if(faixa != null && (faixa.equalsIgnoreCase("branca") || faixa.equalsIgnoreCase("azul") || faixa.equalsIgnoreCase("roxa") || faixa.equalsIgnoreCase("marrom") || faixa.equalsIgnoreCase("preta"))){
            this.faixa = faixa;
        }
    }
    public void setPeso(double peso) {
        if(peso>0)
            this.peso = peso;
    }
    public void setIdade(int idade) {
        if(idade>=3)
            this.idade = idade;
    }
    public int getId() {
        return this.id;
    }
    public String getNome() {
        return this.nome;
    }
    public String getFaixa() {
        return this.faixa;
    }
    public double getPeso() {
        return this.peso;
    }
    public int getIdade() {
        return this.idade;
    }
    @JsonIgnore
    public String getDados(){
        return String.format("Atleta: %s | Faixa: %s | Peso: %.0fkg", this.nome, this.faixa, this.peso);
    }
    @JsonIgnore
    public String getHistorico() {
        String resultado = "Histórico de " + this.nome + ":\n";
        for (Treino t : this.treinos) {
            resultado += "  " + t.getDados() + "\n";
        }
        return resultado;
    }
    public List<Treino> getTreinos(){
        return this.treinos;
    }
    public void registrarPresenca(Treino treino){
        if(treino!=null)
            this.treinos.add(treino);
    }

    @Override
    public String toString() {
        return getDados();
    }


}

