package br.com.studiofilmmaker.entity;

import java.time.LocalDate;
import org.springframework.format.annotation.DateTimeFormat;
import jakarta.persistence.*;

@Entity
@Table(name = "galeria")
public class Galeria {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String tituloProjeto;

    @Column(unique = true, nullable = false)
    private String slug; // Ex: "carolandlucas"

    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private LocalDate dataEvento;

    private String idPastaDrive;
    private String idFotoCapa;
    private String idVideoDestaque;

    private String temaCor = "tema-dark";        // tema-dark, tema-claro, tema-terroso
    private String tipoAnimacao = "anim-fade";   // anim-fade, anim-zoom, anim-slide
    private String fonteTitulo = "fonte-serif";  // fonte-serif, fonte-moderna, fonte-elegante

    private boolean publica;
    private String senhaPin;

    @Column(length = 500)
    private String mensagemBoasVindas;

    public Galeria() {}

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getTituloProjeto() { return tituloProjeto; }
    public void setTituloProjeto(String tituloProjeto) { this.tituloProjeto = tituloProjeto; }
    public String getSlug() { return slug; }
    public void setSlug(String slug) { this.slug = slug; }
    public LocalDate getDataEvento() { return dataEvento; }
    public void setDataEvento(LocalDate dataEvento) { this.dataEvento = dataEvento; }
    public String getIdPastaDrive() { return idPastaDrive; }
    public void setIdPastaDrive(String idPastaDrive) { this.idPastaDrive = idPastaDrive; }
    public String getIdFotoCapa() { return idFotoCapa; }
    public void setIdFotoCapa(String idFotoCapa) { this.idFotoCapa = idFotoCapa; }
    public String getIdVideoDestaque() { return idVideoDestaque; }
    public void setIdVideoDestaque(String idVideoDestaque) { this.idVideoDestaque = idVideoDestaque; }
    public String getTemaCor() { return temaCor; }
    public void setTemaCor(String temaCor) { this.temaCor = temaCor; }
    public String getTipoAnimacao() { return tipoAnimacao; }
    public void setTipoAnimacao(String tipoAnimacao) { this.tipoAnimacao = tipoAnimacao; }
    public String getFonteTitulo() { return fonteTitulo; }
    public void setFonteTitulo(String fonteTitulo) { this.fonteTitulo = fonteTitulo; }
    public boolean isPublica() { return publica; }
    public void setPublica(boolean publica) { this.publica = publica; }
    public String getSenhaPin() { return senhaPin; }
    public void setSenhaPin(String senhaPin) { this.senhaPin = senhaPin; }
    public String getMensagemBoasVindas() { return mensagemBoasVindas; }
    public void setMensagemBoasVindas(String mensagemBoasVindas) { this.mensagemBoasVindas = mensagemBoasVindas; }
}