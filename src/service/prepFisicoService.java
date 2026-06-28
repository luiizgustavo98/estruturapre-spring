package service;

import model.PrepFisico;

import repository.PrepFisicoRepository;


import java.util.List;

public class prepFisicoService {
    private PrepFisicoRepository repository = new PrepFisicoRepository();

    public PrepFisico cadastrar(String nome) {
        Long id = (long) repository.gerarId();
        PrepFisico prepFisico = new PrepFisico(id, nome);
        return repository.salvar(prepFisico);
    }

    public List<PrepFisico> listarPrepFisicos() {
        return repository.listarPreps();
    }

    public PrepFisico buscarPorId(Long id) {
        return repository.buscarPorId(id);
    }
    public boolean deletar(Long id) {
        return repository.deletar(id);
    }

    public PrepFisico atualizar(Long id, String novoNome) {
        return repository.atualizar(id, novoNome);
    }
}
