package model;

import java.time.LocalDate;

public class FormularioPSE {

    private Long id;
    private Atleta atleta;
    private LocalDate dataTreino;
    private String tipoAtividade;

    // Sono
    private int horasSono;
    private int qualidadeSono; // 1-10

    // Carga do treino
    private int duracaoTreino; // em minutos
    private int intensidade; // 1-10

    // Fadiga
    private int fadigaGeral; // 1-10
    private int dorMuscular; // 1-10
    private String localDor;

    // Mental
    private int humor; // 1-10
    private int motivacao; // 1-10

    private String observacao;
    public FormularioPSE(Long id, Atleta atleta, LocalDate dataTreino, String tipoAtividade,
                         int horasSono, int qualidadeSono, int duracaoTreino, int intensidade,
                         int fadigaGeral, int dorMuscular, String localDor,
                         int humor, int motivacao, String observacao) {
        this.id = id;
        this.atleta = atleta;
        this.dataTreino = dataTreino;
        this.tipoAtividade = tipoAtividade;
        this.horasSono = horasSono;
        this.qualidadeSono = qualidadeSono;
        this.duracaoTreino = duracaoTreino;
        this.intensidade = intensidade;
        this.fadigaGeral = fadigaGeral;
        this.dorMuscular = dorMuscular;
        this.localDor = localDor;
        this.humor = humor;
        this.motivacao = motivacao;
        this.observacao = observacao;
    }

    public int getMotivacao() {
        return motivacao;
    }

    public void setMotivacao(int motivacao) {
        this.motivacao = motivacao;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Atleta getAtleta() {
        return atleta;
    }

    public void setAtleta(Atleta atleta) {
        this.atleta = atleta;
    }

    public LocalDate getDataTreino() {
        return dataTreino;
    }

    public void setDataTreino(LocalDate dataTreino) {
        this.dataTreino = dataTreino;
    }

    public String getTipoAtividade() {
        return tipoAtividade;
    }

    public void setTipoAtividade(String tipoAtividade) {
        this.tipoAtividade = tipoAtividade;
    }

    public int getHorasSono() {
        return horasSono;
    }

    public void setHorasSono(int horasSono) {
        this.horasSono = horasSono;
    }

    public int getQualidadeSono() {
        return qualidadeSono;
    }

    public void setQualidadeSono(int qualidadeSono) {
        this.qualidadeSono = qualidadeSono;
    }

    public int getDuracaoTreino() {
        return duracaoTreino;
    }

    public void setDuracaoTreino(int duracaoTreino) {
        this.duracaoTreino = duracaoTreino;
    }

    public int getIntensidade() {
        return intensidade;
    }

    public void setIntensidade(int intensidade) {
        this.intensidade = intensidade;
    }

    public int getFadigaGeral() {
        return fadigaGeral;
    }

    public void setFadigaGeral(int fadigaGeral) {
        this.fadigaGeral = fadigaGeral;
    }

    public int getDorMuscular() {
        return dorMuscular;
    }

    public void setDorMuscular(int dorMuscular) {
        this.dorMuscular = dorMuscular;
    }

    public String getLocalDor() {
        return localDor;
    }

    public void setLocalDor(String localDor) {
        this.localDor = localDor;
    }

    public int getHumor() {
        return humor;
    }

    public void setHumor(int humor) {
        this.humor = humor;
    }

    public String getObservacao() {
        return observacao;
    }

    public void setObservacao(String observacao) {
        this.observacao = observacao;
    }
    @Override
    public String toString() {
        return "PSE{atleta='" + atleta.getNomeAtleta() + "', data=" + dataTreino +
                ", fadiga=" + fadigaGeral + ", humor=" + humor + ", sono=" + horasSono + "h}";
    }
}
