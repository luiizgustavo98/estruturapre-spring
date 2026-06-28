package repository;

import model.Clube;
import java.util.ArrayList;
import java.util.List;

public class ClubeRepository {

    private List<Clube> clubes = new ArrayList<>();
    private int proximoId = 1;

    public Clube salvar(Clube clube) {
        clubes.add(clube);
        proximoId++;
        return clube;
    }

    public List<Clube> listarTodos() {
        return clubes;
    }

    public Clube buscarPorId(Long id) {
        for (Clube c : clubes) {
            if (c.getId().equals(id)) {
                return c;
            }
        }
        return null;
    }

    public Clube buscarPorTreinador(Long idTreinador) {
        for (Clube c : clubes) {
            if (c.getTreinadorClube().getId().equals(idTreinador)) {
                return c;
            }
        }
        return null;
    }

    public boolean deletar(Long id) {
        return clubes.removeIf(c -> c.getId().equals(id));
    }

    public Clube atualizar(Long id, String novoClube) {
        for (Clube c : clubes) {
            if (c.getId().equals(id)) {
                c.setNomeClube(novoClube);

                return c;
            }

        }
        return null;
    }

    public int gerarId() {
        return proximoId;
    }
}
