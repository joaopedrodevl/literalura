package br.com.alura.literalura.service;

import br.com.alura.literalura.dto.BookDTO2;
import br.com.alura.literalura.dto.BookResultsDTO;
import br.com.alura.literalura.dto.DTOConverter;
import br.com.alura.literalura.model.Author;
import br.com.alura.literalura.model.Book;
import br.com.alura.literalura.repository.IAuthorRepository;
import br.com.alura.literalura.repository.IBookRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class BookService {

    private final IBookRepository bookRepository;
    private final IAuthorRepository authorRepository;

    public BookService(IBookRepository bookRepository, IAuthorRepository authorRepository) {
        this.bookRepository = bookRepository;
        this.authorRepository = authorRepository;
    }

    public Book convertToBookModel(BookResultsDTO bookResultsDTO) {
        Author author = new Author(
                null,
                bookResultsDTO.results().getFirst().authors().getFirst().name(),
                bookResultsDTO.results().getFirst().authors().getFirst().birth_year(),
                bookResultsDTO.results().getFirst().authors().getFirst().death_year(),
                null
        );

        Optional<Author> authorOptional = authorRepository.findByName(author.getName());
        if (authorOptional.isPresent()) {
            author = authorOptional.get();
        } else {
            author = authorRepository.save(author);
        }

        Book book = new Book();
        book.setTitle(bookResultsDTO.results().getFirst().title());
        book.setLanguage(bookResultsDTO.results().getFirst().languages().getFirst());
        book.setDownloadCount(bookResultsDTO.results().getFirst().download_count());
        book.setAuthor(author);

        return book;
    }

    public Book saveBook(BookResultsDTO bookResultsDTO) {
        var bookExists = bookRepository.findByTitle(bookResultsDTO.results().getFirst().title());

        if (bookExists != null) {
            return bookExists;
        }

        Book book = convertToBookModel(bookResultsDTO);
        return bookRepository.save(book);
    }

    public List<BookDTO2> findAll() {
        List<Book> books = bookRepository.findAll();
        return books.stream()
                .map(DTOConverter::toBookDTO)
                .collect(Collectors.toList());
    }

    @Transactional(readOnly = true)
    public List<BookDTO2> findByLanguage(String language) {
        return bookRepository.findBookByLanguageIs(language).stream().map(DTOConverter::toBookDTO).collect(Collectors.toList());
    }
}