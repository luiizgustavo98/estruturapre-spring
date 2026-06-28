package model;

import java.util.ArrayList;
import java.util.List;

public class Categoria {
    private Long id;
    private String nome;
    private Clube clube;
    private List<Atleta> atletas;

    public Categoria(Long id, String nome, Clube clube) {
        this.id = id;
        this.nome = nome;
        this.clube = clube;
        this.atletas = new ArrayList<>();
    }

    public Long getId() {
        return id;
    }
    public String getNome() {
        return nome;
    }
    public Clube getClube() {
        return clube;
    }
    public List<Atleta> getAtletas() {
        return atletas;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }
    public void setClube(Clube clube) {
        this.clube = clube;
    }

    public void adicionarAtleta(Atleta atleta) {
        this.atletas.add(atleta);
    }

    @Override
    public String toString() {
        return "Categoria{id=" + id + ", nome='" + nome + "', clube='" + clube.getNomeClube() + "', atletas=" + atletas.size() + "}";
    }
}