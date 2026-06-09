package com.desafio.MusicApp.service;

import com.google.genai.Client;
import com.google.genai.types.GenerateContentResponse;

public class ApiGemini {
    private static final String MODEL_NAME = "gemini-2.5-flash";

    public static void buscarInfoArtista(String nomeArtista){
        String prompt = "Me dê uma breve descrição de quem é o artista músical " + nomeArtista;
        try {
            String responseText = generateText(prompt);
            System.out.println(responseText);
        } catch (Exception e) {
            System.err.println("Erro ao obter resposta da API do Gemini: " + e.getMessage());
            e.printStackTrace();
        }
    }

    public static String generateText(String promptText) throws Exception {
        Client client = new Client();
        GenerateContentResponse response = client.models.generateContent(MODEL_NAME, promptText, null);

        return response.text();
    }
}
