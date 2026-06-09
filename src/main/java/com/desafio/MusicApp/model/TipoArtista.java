package com.desafio.MusicApp.model;

public enum TipoArtista {
    SOLO("Solo"),
    DUPLA("Dupla"),
    BANDA("Banda");

    private String tipoArtista;

    TipoArtista(String tipoArista) {
        this.tipoArtista = tipoArista;
    }

    public static TipoArtista fromString(String texto){
        for (TipoArtista tipo : TipoArtista.values()){
            if (tipo.tipoArtista.equalsIgnoreCase(texto)){
                return tipo;
            }
        }
        throw new IllegalArgumentException("Nenhum tipo correspondente encontrado para o texto " + texto + "!");
    }

}
