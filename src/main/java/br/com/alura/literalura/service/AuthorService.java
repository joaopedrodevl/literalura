package br.com.alura.literalura.service;

import br.com.alura.literalura.dto.AuthorDTO;
import br.com.alura.literalura.dto.AuthorDTO2;
import br.com.alura.literalura.dto.DTOConverter;
import br.com.alura.literalura.model.Author;
import br.com.alura.literalura.repository.IAuthorRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class AuthorService {
    private final IAuthorRepository authorRepository;

    public AuthorService(IAuthorRepository authorRepository) {
        this.authorRepository = authorRepository;
    }

    @Transactional(readOnly = true)
    public List<AuthorDTO2> findAll() {
        List<Author> authors = authorRepository.findAll();
        return authors.stream().map(DTOConverter::toAuthorDTO2).collect(Collectors.toList());
    }

    @Transactional(readOnly = true)
    public List<Author> findAuthorLiveInYear(int year) {
        return authorRepository.findAuthorLiveInYear(year);
    }
}
