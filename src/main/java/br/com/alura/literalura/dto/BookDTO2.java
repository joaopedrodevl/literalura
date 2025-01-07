package br.com.alura.literalura.dto;

import java.util.List;

public record BookDTO2(
        Long id,
        String title,
        String language,
        int downloadCount,
        List<AuthorDTO> authors
) {
}
