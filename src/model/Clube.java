package model;

import java.util.ArrayList;
import java.util.List;

public class Clube {

    private Long id;
    private String nomeClube;
    private Treinador treinadorClube; //
    private PrepFisico prepFisico;     // ←
    private List<Categoria> categorias;

    public Clube(Long id, String nomeClube, Treinador treinadorClube, PrepFisico PrepFisico) {
        this.id = id;
        this.nomeClube = nomeClube;
        this.treinadorClube = treinadorClube;
        this.prepFisico = prepFisico;
        this.categorias = new ArrayList<>();
    }

    public Long getId() {
        return id;
    }
    public String getNomeClube() {
        return nomeClube;
    }
    public Treinador getTreinadorClube() {
        return treinadorClube;
    }
    public PrepFisico getPrepFisico() {
        return prepFisico;
    }
    public List<Categoria> getCategorias() {
        return categorias;
    }

    public void setNomeClube(String nomeClube) {
        this.nomeClube = nomeClube;
    }
    public void setTreinadorClube(Treinador treinadorClube) {
        this.treinadorClube = treinadorClube;
    }
    public void setPrepFisico(PrepFisico prepFisico) {
        this.prepFisico = prepFisico;
    }

    public void adicionarCategoria(Categoria categoria) {
        this.categorias.add(categoria);
    }

    @Override
    public String toString() {
        return "Clube{id=" + id + ", nome='" + nomeClube +
                "', treinador='" + treinadorClube.getNomeTreinador() +
                "', categorias=" + categorias.size() + "}";
    }
}