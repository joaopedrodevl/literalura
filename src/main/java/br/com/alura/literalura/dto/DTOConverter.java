package br.com.alura.literalura.dto;

import br.com.alura.literalura.model.Author;
import br.com.alura.literalura.model.Book;

import java.util.List;
import java.util.stream.Collectors;

public class DTOConverter {

    public static AuthorDTO toAuthorDTO(Author author) {
        return new AuthorDTO(
                author.getName(),
                author.getBirthYear(),
                author.getDeathYear()
        );
    }

    public static AuthorDTO2 toAuthorDTO2(Author author) {
        List<String> bookDTOS = author.getBooks() != null ? author.getBooks().stream().map(Book::getTitle).collect(Collectors.toList()) : List.of();
        return new AuthorDTO2(
                author.getName(),
                author.getBirthYear(),
                author.getDeathYear(),
                bookDTOS
        );
    }

    public static BookDTO2 toBookDTO(Book book) {
        List<AuthorDTO> authors = book.getAuthor() != null ? List.of(toAuthorDTO(book.getAuthor())) : List.of();
        return new BookDTO2(
                book.getId(),
                book.getTitle(),
                book.getLanguage(),
                book.getDownloadCount(),
                authors
        );
    }

    public static Author toAuthorEntity(AuthorDTO authorDTO) {
        return new Author(
                null,
                authorDTO.name(),
                authorDTO.birth_year(),
                authorDTO.death_year(),
                null
        );
    }

    public static Book toBookEntity(BookDTO2 bookDTO) {
        Author author = bookDTO.authors() != null && !bookDTO.authors().isEmpty() ? toAuthorEntity(bookDTO.authors().getFirst()) : null;
        return new Book(
                bookDTO.id(),
                bookDTO.title(),
                bookDTO.language(),
                bookDTO.downloadCount(),
                author
        );
    }
}