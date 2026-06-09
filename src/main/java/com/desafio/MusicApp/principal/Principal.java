package com.desafio.MusicApp.principal;

import com.desafio.MusicApp.model.Artista;
import com.desafio.MusicApp.model.Musica;
import com.desafio.MusicApp.repository.ArtistaRepository;
import com.desafio.MusicApp.service.ApiGemini;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.Scanner;

public class Principal {
    private int opcao = -1;
    private Scanner leitura = new Scanner(System.in);
    private ArtistaRepository repository;
    List<Artista> artistas = new ArrayList<>();
    List<Musica> musicas = new ArrayList<>();

    public Principal(ArtistaRepository repository) {
        this.repository = repository;
    }

    public void exibirMenu() {
        while (opcao != 0){
            System.out.println("""
                *** MUSIC APP ***
                Digite a opção desejada: 
                1 - Cadastrar Artista
                2 - Cadastrar Música
                3 - Listar Músicas
                4 - Buscar Músicas por Artistas
                5 - Pesquisar dados sobre um artista
                0 - Sair
                """);
                opcao = leitura.nextInt();
                leitura.nextLine();

                switch (opcao){
                    case 1:
                        cadastrarArtista();
                        break;
                    case 2:
                        cadastrarMusica();
                        break;
                    case 3:
                        listarMusicas();
                        break;
                    case 4:
                        buscarMusicasPorArtistas();
                        break;
                    case 5:
                        pesquisarDadosArtista();
                        break;
                    case 0:
                        System.out.println("Finalizando...");
                        break;
                    default:
                        System.out.println("Digite uma opção válida!");
                }
            }
        }

    private void cadastrarArtista() {
        var continuar = "S";
        while (!continuar.equalsIgnoreCase("N")){
            System.out.println("Digite o nome do artista: ");
            var nomeArtista = leitura.nextLine();
            System.out.println("Qual o tipo do artista? (Solo/Dupla/Banda)");
            var tipoArtista = leitura.nextLine();
            var artista = new Artista(nomeArtista, tipoArtista);
            repository.save(artista);
            System.out.println("Artista cadstrado: ");
            System.out.println(artista);
            System.out.println("Deseja cadastrar outro artista? (S/N)");
            continuar = leitura.nextLine();
        }
    }

    private void cadastrarMusica() {
        System.out.println("Lista de Artistas Cadastrados: ");
        listarArtistas();
        System.out.println("Digite o nome de um artista para cadastrar uma música: ");
        var nomeArtista = leitura.nextLine();
        Optional<Artista> artista = artistas.stream()
                .filter(a -> a.getNome().toLowerCase().equalsIgnoreCase(nomeArtista.toLowerCase()))
                .findFirst();

        if (artista.isPresent()){
            musicas = repository.listarMusicasPorArtista(artista.get().getNome());
            var continuar = "S";
            while (!continuar.equalsIgnoreCase("N")){
                System.out.println("Digite o título da música: ");
                var tituloMusica = leitura.nextLine();
                System.out.println("Digite o album da música: ");
                var albumMusica = leitura.nextLine();
                var musica = new Musica(tituloMusica, albumMusica, artista.get());
                musicas.add(musica);
                artista.get().setMusicas(musicas);
                repository.save(artista.get());
                System.out.println(musica);
                System.out.println("Deseja cadastrar outra música? (S/N)");
                continuar = leitura.nextLine();
            }
        } else {
            System.out.println("Nenhum artista chamado " + nomeArtista + " encontrado!");
        }
    }

    private void listarArtistas() {
        artistas = repository.listarArtistas();
        artistas.forEach(System.out::println);
    }

    private void listarMusicas() {
        musicas = repository.listarMusicas();
        musicas.forEach(System.out::println);
    }

    private void buscarMusicasPorArtistas() {
        System.out.println("Digite um artista para buscar músicas: ");
        var nomeArtista = leitura.nextLine();
        musicas = repository.listarMusicasPorArtista(nomeArtista);
        musicas.forEach(System.out::println);
    }

    private void pesquisarDadosArtista() {
        System.out.println("Digite o nome de um artista que queira saber mais sobre: ");
        var nomeArtista = leitura.nextLine();
        try {
            ApiGemini.buscarInfoArtista(nomeArtista);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}
