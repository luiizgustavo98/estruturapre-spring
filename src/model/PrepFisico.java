package model;

import java.util.ArrayList;
import java.util.List;

public class PrepFisico {
    private Long id;
    private String nomePrepFisico;
    private List<Clube> clubes;

    public PrepFisico(Long id, String nomePrepFisico) {
        this.id = id;
        this.nomePrepFisico = nomePrepFisico;
        this.clubes = new ArrayList<>();
    }

    public Long getId() {
        return id;
    }
    public String getNomePrepFisico() {
        return nomePrepFisico;
    }
    public List<Clube> getClubes() {
        return clubes;
    }

    public void setNomePrepFisico(String nomePrepFisico) {
        this.nomePrepFisico = nomePrepFisico;
    }

    public void adicionarClube(Clube clube) {
        this.clubes.add(clube);
    }

    @Override
    public String toString() {
        return "PrepFisico{id=" + id + ", nome='" + nomePrepFisico + "'}";
    }
}