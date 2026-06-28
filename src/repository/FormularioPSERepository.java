package repository;

import model.FormularioPSE;

import java.util.ArrayList;
import java.util.List;

public class FormularioPSERepository {
    private List<FormularioPSE> formulario=new ArrayList<>();
    private int proximoId=1;

    public FormularioPSE salvar(FormularioPSE novoFormulario) { // ← mudou o nome
        formulario.add(novoFormulario); // ← agora ficou claro
        proximoId++;
        return novoFormulario;
    }
    public List<FormularioPSE> listarTodos() {
        return formulario;
    }

    public List<FormularioPSE> listarPorAtleta(Long idAtleta) {
        List<FormularioPSE> resultado = new ArrayList<>();
        for (FormularioPSE f : formulario) {
            if (f.getAtleta().getIdAtleta().equals(idAtleta)) {
                resultado.add(f);
            }
        }
        return resultado;
    }

    public int gerarId() {
        return proximoId;
    }
}

