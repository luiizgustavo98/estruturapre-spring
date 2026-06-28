package service;

import model.Treinador;
import repository.TreinadorRepository;
import java.util.List;

public class TreinadorService {

    private TreinadorRepository repository = new TreinadorRepository();

    public Treinador cadastrar(String nome) {
        Long id = (long) repository.gerarId();
        Treinador treinador = new Treinador(id, nome);
        return repository.salvar(treinador);
    }

    public List<Treinador> listarTreinadores() {
        return repository.listarTreinadores();
    }

    public Treinador buscarPorId(Long id) {
        return repository.buscarPorId(id);
    }

    public boolean deletar(Long id) {
        return repository.deletar(id);
    }

    public Treinador atualizar(Long id, String novoNome) {
        return repository.atualizar(id, novoNome);
    }
}