package br.com.alura.literalura.repository;

import br.com.alura.literalura.model.Author;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;
import java.util.Optional;

public interface IAuthorRepository extends JpaRepository<Author, Long> {
    Optional<Author> findByName(String name);

    @Query(
        "SELECT a FROM author a WHERE a.birthYear <= :year AND a.deathYear >= :year"
    )
    List<Author> findAuthorLiveInYear(int year);
}
