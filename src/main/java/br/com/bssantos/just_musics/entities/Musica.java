package br.com.bssantos.just_musics.entities;

import jakarta.persistence.*;

@Entity
@Table(name = "musicas")
public class Musica {

    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String duracao;

    @ManyToOne
    private Artista artista;

    public Musica() {
    }

    public Musica(String duracao, Artista artista) {
        this.duracao = duracao;
        this.artista = artista;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getDuracao() {
        return duracao;
    }

    public void setDuracao(String duracao) {
        this.duracao = duracao;
    }

    public Artista getArtista() {
        return artista;
    }

    public void setArtista(Artista artista) {
        this.artista = artista;
    }
}
