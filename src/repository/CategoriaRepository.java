package repository;

import model.Atleta;
import model.Categoria;
import java.util.ArrayList;
import java.util.List;

public class CategoriaRepository {

    private List<Categoria> categorias = new ArrayList<>();
    private int proximoId = 1;

    public Categoria salvar(Categoria categoria) {
        categorias.add(categoria);
        proximoId++;
        return categoria;
    }

    public List<Categoria> listarTodos() {
        return categorias;
    }

    public Categoria buscarPorId(Long id) {
        for (Categoria c : categorias) {
            if (c.getId().equals(id)) {
                return c;
            }
        }
        return null;
    }

    public List<Categoria> listarPorClube(Long idClube) {
        List<Categoria> resultado = new ArrayList<>();
        for (Categoria c : categorias) {
            if (c.getClube().getId().equals(idClube)) {
                resultado.add(c);
            }
        }
        return resultado;
    }

    public boolean deletar(Long id) {
        return categorias.removeIf(c -> c.getId().equals(id));
    }

    public int gerarId() {
        return proximoId;
    }
    public Categoria atualizar(Long id, String novaCategoria) {
        for (Categoria c : categorias) {
            if (c.getId().equals(id)) {
                c.setNome(novaCategoria);

                return c;
            }

        }
        return null;
    }

}