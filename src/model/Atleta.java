package model;

public class Atleta {

    private Long idAtleta;
    private String nomeAtleta;
    private int idadeAtleta;
    private Categoria categoria;

    public Atleta(Long idAtleta, String nomeAtleta, int idadeAtleta, Categoria categoria) {
        this.idAtleta = idAtleta;
        this.nomeAtleta = nomeAtleta;
        this.idadeAtleta = idadeAtleta;
        this.categoria = categoria;
    }

    public Long getIdAtleta() {
        return idAtleta;
    }
    public String getNomeAtleta() {
        return nomeAtleta;
    }
    public int getIdadeAtleta() {
        return idadeAtleta;
    }
    public Categoria getCategoria() {
        return categoria;
    }

    public void setNomeAtleta(String nomeAtleta) {
        this.nomeAtleta = nomeAtleta;
    }
    public void setIdadeAtleta(int idadeAtleta) {
        this.idadeAtleta = idadeAtleta;
    }
    public void setCategoria(Categoria categoria) {
        this.categoria = categoria;
    }

    @Override
    public String toString() {
        return "Atleta{id=" + idAtleta + ", nome='" + nomeAtleta + "', idade=" + idadeAtleta + ", categoria='" + categoria.getNome() + "'}";
    }
}