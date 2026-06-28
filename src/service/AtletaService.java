package service;

import model.Atleta;
import model.Categoria;
import repository.AtletaRepository;
import java.util.List;

public class AtletaService {

    private AtletaRepository repository = new AtletaRepository();

    public Atleta cadastrar(String nomeAtleta, int idadeAtleta, Categoria categoria) {
        if (nomeAtleta == null || nomeAtleta.isBlank()) {
            throw new IllegalArgumentException("Nome não pode ser vazio!");
        }
        Long idAtleta = (long) repository.gerarId();
        Atleta novoAtleta = new Atleta(idAtleta, nomeAtleta, idadeAtleta, categoria);
        return repository.salvar(novoAtleta);
    }
    public Atleta buscarPorId(Long id) {
        return repository.buscarPorId(id);
    }
    public List<Atleta> listarAtletas() {
        return repository.listarAtletas();
    }

    public boolean deletar(Long idAtleta) {
        return repository.deletar(idAtleta);
    }

    public Atleta atualizar(Long id, String novoNome, int novaIdade) {
        return repository.atualizar(id, novoNome, novaIdade);
    }
}