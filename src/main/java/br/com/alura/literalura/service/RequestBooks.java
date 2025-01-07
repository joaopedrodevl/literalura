package br.com.alura.literalura.service;

import br.com.alura.literalura.dto.BookResultsDTO;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

public class RequestBooks {
    private final String url = "https://gutendex.com/books";

    public String requestBookByTitle(String title) {
        var titleToSearch = title.replace(" ", "+").toLowerCase();

        // Fazendo requisição GET para a URL com o título do livro
        var client = HttpClient.newBuilder().followRedirects(HttpClient.Redirect.ALWAYS).build();
        var request = HttpRequest.newBuilder()
            .uri(URI.create(url + "?search=" + titleToSearch))
            .build();

        HttpResponse<String> response = null;

        try {
            response = client.send(request, HttpResponse.BodyHandlers.ofString());
        } catch (Exception e) {
            throw new RuntimeException("Erro ao fazer requisição", e);
        }

        return response.body();
    }

    public void displayBookInfo(BookResultsDTO bookResultsDTO) {
        System.out.println("Livro encontrado: ");
        bookResultsDTO.results().forEach(b -> {
            System.out.println("Título: " + b.title());
            System.out.println("Autores: ");
            b.authors().forEach(a -> {
                System.out.println("Nome: " + a.name());
            });
            System.out.println("Idiomas: ");
            b.languages().forEach(l -> {
                System.out.println("Idioma: " + l);
            });
            System.out.println("Número de downloads: " + b.download_count());
        });
    }
}
