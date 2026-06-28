package service;

import model.FormularioPSE;

public class FadigaService {

    public String calcularNivelFadiga(FormularioPSE formulario) {

        int pontuacao = 0;

        // Sono
        if (formulario.getHorasSono() < 6) pontuacao += 3;
        else if (formulario.getHorasSono() < 7) pontuacao += 2;
        else if (formulario.getHorasSono() < 8) pontuacao += 1;

        if (formulario.getQualidadeSono() <= 4) pontuacao += 3;
        else if (formulario.getQualidadeSono() <= 6) pontuacao += 2;
        else if (formulario.getQualidadeSono() <= 8) pontuacao += 1;

        // Fadiga e dor
        if (formulario.getFadigaGeral() >= 8) pontuacao += 3;
        else if (formulario.getFadigaGeral() >= 6) pontuacao += 2;
        else if (formulario.getFadigaGeral() >= 4) pontuacao += 1;

        if (formulario.getDorMuscular() >= 8) pontuacao += 3;
        else if (formulario.getDorMuscular() >= 6) pontuacao += 2;
        else if (formulario.getDorMuscular() >= 4) pontuacao += 1;

        // Mental
        if (formulario.getHumor() <= 4) pontuacao += 3;
        else if (formulario.getHumor() <= 6) pontuacao += 2;
        else if (formulario.getHumor() <= 8) pontuacao += 1;

        if (formulario.getMotivacao() <= 4) pontuacao += 3;
        else if (formulario.getMotivacao() <= 6) pontuacao += 2;
        else if (formulario.getMotivacao() <= 8) pontuacao += 1;


        if (pontuacao >= 12) {
            return "🔴 VERMELHO - Fadiga elevada! Atleta precisa de descanso.";
        } else if (pontuacao >= 6) {
            return "🟡 AMARELO - Atenção! Monitorar o atleta.";
        } else {
            return "🟢 VERDE - Atleta em boa condição.";
        }
    }
}