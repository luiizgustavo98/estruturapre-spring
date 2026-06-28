package repository;

import model.Atleta;

import java.util.ArrayList;
import java.util.List;

public class AtletaRepository {

    private List<Atleta> atletas = new ArrayList<>();
    private int proximoId=1;

    public Atleta buscarPorId(Long id) {
        for (Atleta a : atletas) {
            if (a.getIdAtleta().equals(id)) {
                return a;
            }
        }
        return null;
    }
    public Atleta salvar(Atleta atleta) {
        atletas.add(atleta);
        proximoId++;
        return atleta;
    }

    public List<Atleta> listarAtletas() {
        return atletas;
    }
    public Atleta buscarPorId(int id) {
        for (int i = 0; i < atletas.size(); i++) {
            if (atletas.get(i).getIdAtleta() == id) {
                return atletas.get(i);
            }
        }
        return null;
    }
    public Atleta atualizar(Long id, String novoNome, int novaIdade) {
        for (Atleta a : atletas) {
            if (a.getIdAtleta().equals(id)) {
                a.setNomeAtleta(novoNome);
                a.setIdadeAtleta(novaIdade);
                return a;
            }

        }
        return null;
    }

public boolean deletar(Long idAtleta) {
    return atletas.removeIf(a -> a.getIdAtleta() == idAtleta);
}

public int gerarId() {
    return proximoId;
}

}
