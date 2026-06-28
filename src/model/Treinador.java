package model;

import java.util.ArrayList;
import java.util.List;

public class Treinador {

    private Long id;
    private String nomeTreinador;
    private List<Clube> clube;

    public Treinador(Long id, String nomeTreinador) {
        this.nomeTreinador=nomeTreinador;
        this.id=id;
        this.clube = new ArrayList<>();
    }
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public List<Clube> getClube() {
        return clube;
    }

    public void setClube(List<Clube> clube) {
        this.clube = clube;
    }

    public String getNomeTreinador() {
        return nomeTreinador;
    }

    public void setNomeTreinador(String nomeTreinador) {
        this.nomeTreinador = nomeTreinador;
    }
    @Override
    public String toString() {
        return "Treinador{id=" + id + ", nome='" + nomeTreinador + "', clubes=" + clube.size() + "}";
    }

 }
