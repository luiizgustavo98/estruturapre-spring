package service;

import model.Clube;
import model.PrepFisico;
import model.Treinador;
import repository.ClubeRepository;
import java.util.List;

public class ClubeService {

    private ClubeRepository repository = new ClubeRepository();

    public Clube cadastrar(String nomeClube, Treinador treinador, PrepFisico prepFisico) {
        Long id = (long) repository.gerarId();
        Clube clube = new Clube(id, nomeClube, treinador, prepFisico);
        return repository.salvar(clube);
    }

    public List<Clube> listarTodos() {
        return repository.listarTodos();
    }

    public Clube buscarPorId(Long id) {
        return repository.buscarPorId(id);
    }
    public boolean deletar(Long id) {
        boolean removido = repository.deletar(id);
        if (!removido) {
            System.out.println("Clube com id " + id + " não encontrado.");
        } else {
            System.out.println("Clube deletade com sucesso!");
        }
        return removido;
    }

    public Clube atualizar(Long id, String novoClube) {
        Clube atualizado = repository.atualizar(id, novoClube);
        if (atualizado == null) {
            System.out.println("Clube com id " + id + " não encontrado.");
        } else {
            System.out.println("Clube atualizado com sucesso!");
        }
        return atualizado;
    }
}