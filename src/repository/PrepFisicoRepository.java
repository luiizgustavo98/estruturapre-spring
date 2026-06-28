package repository;

import model.Clube;
import model.PrepFisico;
import model.Treinador;

import java.util.ArrayList;
import java.util.List;

public class PrepFisicoRepository {
    private List<PrepFisico> prepFisicos = new ArrayList<>();
    private int proximoId = 1;

    public PrepFisico salvar(PrepFisico novoPrep) {
        prepFisicos.add(novoPrep);
        proximoId++;
        return novoPrep;
    }
    public List<PrepFisico> listarPreps() {
        return prepFisicos;
    }

    public PrepFisico buscarPorId(Long id) {
        for (PrepFisico p : prepFisicos) {
            if (p.getId().equals(id)) {
                return p;
            }
        }
        return null;
    }

    public boolean deletar(Long id) {
        return prepFisicos.removeIf(p -> p.getId().equals(id));
    }
    public PrepFisico atualizar(Long id, String novoPrep) {
        for (PrepFisico p : prepFisicos) {
            if (p.getId().equals(id)) {
                p.setNomePrepFisico(novoPrep);

                return p;
            }

        }
        return null;
    }
    public int gerarId() {
        return proximoId;
    }
}

