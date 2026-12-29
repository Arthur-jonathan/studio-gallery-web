package br.com.studiofilmmaker.dto;


public class MidiaDriveDTO {
    private String idArquivo;
    private String nome;
    private String tipo; // "FOTO" ou "VIDEO"
    private String urlVisualizacao;
    private String urlDownload;

    public MidiaDriveDTO(String idArquivo, String nome, String tipo) {
        this.idArquivo = idArquivo;
        this.nome = nome;
        this.tipo = tipo;
        if ("VIDEO".equals(tipo)) {
            this.urlVisualizacao = "https://drive.google.com/file/d/" + idArquivo + "/preview";
        } else {
            this.urlVisualizacao = "https://drive.google.com/thumbnail?id=" + idArquivo + "&sz=w1600";
        }
        this.urlDownload = "https://drive.google.com/uc?export=download&id=" + idArquivo;
    }

    public String getIdArquivo() { return idArquivo; }
    public String getNome() { return nome; }
    public String getTipo() { return tipo; }
    public String getUrlVisualizacao() { return urlVisualizacao; }
    public String getUrlDownload() { return urlDownload; }
}