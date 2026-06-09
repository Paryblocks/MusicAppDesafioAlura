package com.desafio.MusicApp.repository;

import com.desafio.MusicApp.model.Artista;
import com.desafio.MusicApp.model.Musica;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface ArtistaRepository extends JpaRepository <Artista, Long>{

    @Query("SELECT a FROM Artista a")
    List<Artista> listarArtistas();

    @Query("SELECT m FROM Musica m")
    List<Musica> listarMusicas();

    @Query("SELECT m FROM Artista a JOIN a.musicas m WHERE a.nome = :artista")
    List<Musica> listarMusicasPorArtista(String artista);
}
