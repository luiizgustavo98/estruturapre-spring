package repository;

import model.Clube;
import model.Treinador;

import java.util.ArrayList;
import java.util.List;

public class TreinadorRepository {
    private List<Treinador> treinadores = new ArrayList<>();
    private int proximoId = 1;

    public Treinador salvar(Treinador novoTreinador) {
        treinadores.add(novoTreinador);
        proximoId++;
        return novoTreinador;
    }
    public List<Treinador> listarTreinadores() {
        return treinadores;
    }

    public Treinador buscarPorId(Long id) {
        for (Treinador t : treinadores) {
            if (t.getId().equals(id)) {
                return t;
            }
        }
        return null;
    }

    public boolean deletar(Long id) {
        return treinadores.removeIf(t -> t.getId().equals(id));
    }
    public Treinador atualizar(Long id, String novoTreinador) {
        for (Treinador t : treinadores) {
            if (t.getId().equals(id)) {
                t.setNomeTreinador(novoTreinador);

                return t;
            }

        }
        return null;
    }
    public int gerarId() {
        return proximoId;
    }
}

