package br.com.alura.literalura;

import br.com.alura.literalura.dto.BookResultsDTO;
import br.com.alura.literalura.model.Book;
import br.com.alura.literalura.repository.IBookRepository;
import br.com.alura.literalura.service.AuthorService;
import br.com.alura.literalura.service.BookService;
import br.com.alura.literalura.service.ConvertDataJson;
import br.com.alura.literalura.service.RequestBooks;
import br.com.alura.literalura.utils.Display;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.util.Scanner;

@SpringBootApplication
public class LiteraluraApplication implements CommandLineRunner {

	private final BookService bookService;
	private final AuthorService authorService;

    public LiteraluraApplication(BookService bookService, AuthorService authorService) {
        this.bookService = bookService;
        this.authorService = authorService;
    }

    public static void main(String[] args) {
		SpringApplication.run(LiteraluraApplication.class, args);
	}

	@Override
	public void run(String... args) throws Exception {
		var scanner = new Scanner(System.in);
		var op = -1;
		var display = new Display();
		var requestBooks = new RequestBooks();
		var convertDataJson = new ConvertDataJson(new ObjectMapper());

		while (op != 0) {
			display.display_menu();

			try {
				op = scanner.nextInt();
			} catch (Exception e) {
				System.out.println("Opção inválida");
				scanner.nextLine();
				continue;
			}

			switch (op) {
				case 1:
					System.out.println("Digite o nome do livro para buscar:");
					scanner.nextLine();
					var title = scanner.nextLine();
					var book = requestBooks.requestBookByTitle(title);
					var json = convertDataJson.convertDataJson(book, BookResultsDTO.class);
					if (json.results().isEmpty()) {
						System.out.println("Livro não encontrado");
						break;
					}
					// Salvando json no banco
					bookService.saveBook(json);
					requestBooks.displayBookInfo(json);
					break;
				case 2:
					System.out.println("Listar livros cadastrados");
					var books = bookService.findAll();
					for (var b : books) {
						System.out.println("Título: " + b.title());
						System.out.println("Idioma: " + b.language());
						System.out.println("Número de downloads: " + b.downloadCount());
						System.out.println("Autores: ");
						for (var a : b.authors()) {
							System.out.println("Nome: " + a.name());
						}
					}
					break;
				case 3:
					System.out.println("Listar autores cadastrados");
					var authors = authorService.findAll();
					for (var a : authors) {
						System.out.println("Nome: " + a.name());
						System.out.println("Ano de nascimento: " + a.birth_year());
						System.out.println("Ano de morte: " + a.death_year());
						System.out.println("Livros: " + a.books());
					}
					break;
				case 4:
					System.out.println("Listar autores vivos em determinado ano");
					System.out.println("Digite o ano:");
					var year = scanner.nextInt();
					var authorsLiveInYear = authorService.findAuthorLiveInYear(year);
					if (authorsLiveInYear.isEmpty()) {
						System.out.println("Nenhum autor encontrado");
						break;
					}

					for (var a : authorsLiveInYear) {
						System.out.println("Nome: " + a.getName());
					}
					break;
				case 5:
					System.out.println("Listar livros em determinado idioma");
					System.out.println("Digite o idioma:");
					System.out.println("en - Inglês");
					System.out.println("pt - Português");
					System.out.println("es - Espanhol");
					System.out.println("fr - Francês");
					var language = scanner.next();
					var booksByLanguage = bookService.findByLanguage(language);
					if (booksByLanguage.isEmpty()) {
						System.out.println("Nenhum livro encontrado");
						break;
					}

					for (var b : booksByLanguage) {
						System.out.println("Título: " + b.title());
						System.out.println("Idioma: " + b.language());
						System.out.println("Número de downloads: " + b.downloadCount());
						System.out.println("Autor: " + b.authors().getFirst().name());
					}
					break;
				case 0:
					System.out.println("Saindo...");
					break;
				default:
					System.out.println("Opção inválida");
					break;
			}
		}
	}
}
