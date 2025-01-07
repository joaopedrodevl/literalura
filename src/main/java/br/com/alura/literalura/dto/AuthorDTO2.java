package br.com.alura.literalura.dto;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import java.util.List;

@JsonIgnoreProperties(ignoreUnknown = true)
public record AuthorDTO2(
        String name,
        Integer birth_year,
        Integer death_year,
        List<String> books
) {
}
