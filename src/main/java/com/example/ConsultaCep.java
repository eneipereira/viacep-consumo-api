package com.example;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.time.Duration;
import java.util.Scanner;

import com.fasterxml.jackson.databind.ObjectMapper;

public class ConsultaCep {

    private static final HttpClient CLIENT = HttpClient.newBuilder()
            .connectTimeout(Duration.ofSeconds(10))
            .build();

    private static final ObjectMapper MAPPER = new ObjectMapper();

    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            while (true) {
                System.out.print("\nDigite o CEP (ou 'sair' para encerrar): ");
                String cep = scanner.nextLine();

                if ("sair".equalsIgnoreCase(cep.trim())) {
                    break;
                }

                try {
                    Endereco endereco = fetchCepData(cep);

                    System.out.println("\n=== Informações do CEP ===");
                    System.out.println("CEP: " + endereco.getCep());
                    System.out.println("Logradouro: " + endereco.getLogradouro());
                    System.out.println("Bairro: " + endereco.getBairro());
                    System.out.println("Localidade: " + endereco.getLocalidade() + " - " + endereco.getUf());
                } catch (IllegalArgumentException e) {
                    System.err.println("Aviso: " + e.getMessage());
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                    System.err.println("A consulta foi interrompida: " + e.getMessage());
                    break;
                } catch (Exception e) {
                    System.err.println("Erro ao consultar o CEP: " + e.getMessage());
                }
            }
        }
    }

    public static Endereco fetchCepData(String cep) throws IOException, InterruptedException {
        String cepLimpo = cep != null ? cep.replaceAll("[^0-9]", "") : "";

        if (cepLimpo.length() != 8) {
            throw new IllegalArgumentException("CEP deve conter 8 dígitos.");
        }

        String url = "https://viacep.com.br/ws/" + cepLimpo + "/json/";

        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(url))
                .header("Accept", "application/json")
                .GET()
                .build();

        HttpResponse<String> response = CLIENT.send(request, HttpResponse.BodyHandlers.ofString());

        if (response.statusCode() != 200 && response.statusCode() != 400) {
            throw new IOException("Falha de comunicação com a API. HTTP Status: " + response.statusCode());
        }

        if (response.statusCode() == 400) {
            throw new IllegalArgumentException("CEP inválido: " + cepLimpo);
        }

        String body = response.body();

        if (body.contains("\"erro\": \"true\"") || body.contains("\"erro\": true")) {
            throw new IllegalArgumentException("CEP inexistente: " + cepLimpo);
        }

        return MAPPER.readValue(body, Endereco.class);
    }
}
