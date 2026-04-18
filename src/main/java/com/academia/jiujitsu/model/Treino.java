package com.academia.jiujitsu.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Treino {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    private String data;
    private String tipo;
    private int duracaoMinutos;
    public Treino() {}
    public Treino(int id, String data, String tipo, int duracaoMinutos){
        setId(id);
        setData(data);
        setTipo(tipo);
        setDuracaoMinutos(duracaoMinutos);
    }
    public void setId(int id) {
        if(id>0)
            this.id = id;
    }

    public void setData(String data) {
        this.data = data;
    }

    public void setTipo(String tipo) {
        if(tipo != null && (tipo.equalsIgnoreCase("tecnico") || tipo.equalsIgnoreCase("fisico") || tipo.equalsIgnoreCase("sparring")))
            this.tipo = tipo;
    }

    public void setDuracaoMinutos(int duracaoMinutos) {
        if(duracaoMinutos>0)
            this.duracaoMinutos = duracaoMinutos;
    }

    public int getId() {
        return this.id;
    }

    public String getData() {
        return this.data;
    }

    public String getTipo() {
        return this.tipo;
    }

    public int getDuracaoMinutos() {
        return this.duracaoMinutos;
    }
    @JsonIgnore
    public String getDados(){
        return String.format("Treino: %s | Data: %s | Duracao em Minutos: %d", getTipo(), getData(), getDuracaoMinutos());
    }
    @Override
    public String toString() {
        return getDados();
    }
}
