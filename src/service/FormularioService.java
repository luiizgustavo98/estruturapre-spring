package service;

import model.Atleta;
import model.FormularioPSE;
import repository.FormularioPSERepository;

import java.time.LocalDate;
import java.util.List;

public class FormularioService {

    private FormularioPSERepository repository=new FormularioPSERepository();

    public FormularioPSE cadastrar(Atleta atleta, String tipoAtividade, int horasSono, int qualidadeSono,
                                   int duracaoTreino, int intensidade,
                                   int fadigaGeral, int dorMuscular, String localDor,
                                   int humor, int motivacao, String observacao) {
        Long id = (long) repository.gerarId();
        FormularioPSE formulario = new FormularioPSE(
                id, atleta, LocalDate.now(), tipoAtividade,
                horasSono, qualidadeSono,
                duracaoTreino, intensidade,
                fadigaGeral, dorMuscular, localDor,
                humor, motivacao, observacao
        );
        return repository.salvar(formulario);
    }
    public List<FormularioPSE> listarPorAtleta(Long idAtleta) {
        return repository.listarPorAtleta(idAtleta);

    }
}
