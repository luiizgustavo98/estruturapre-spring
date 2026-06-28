package service;

import model.Atleta;
import model.Categoria;
import model.Clube;
import repository.CategoriaRepository;
import java.util.List;

public class CategoriaService {

    private CategoriaRepository repository = new CategoriaRepository();

    public Categoria cadastrar(String nome, Clube clube) {
        Long id = (long) repository.gerarId();
        Categoria categoria = new Categoria(id, nome, clube);
        return repository.salvar(categoria);
    }

    public List<Categoria> listarTodos() {
        return repository.listarTodos();
    }

    public Categoria buscarPorId(Long id) {
        return repository.buscarPorId(id);
    }

    public boolean deletar(Long id) {
        return repository.deletar(id);
    }

    public Categoria atualizar(Long id, String novaCategoria) {
        return repository.atualizar(id, novaCategoria);
    }
}