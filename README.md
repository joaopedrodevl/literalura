# Projeto LiterAlura

## Descrição

O projeto LiterAlura é uma aplicação desenvolvida em Java utilizando o framework Spring Boot. O objetivo do projeto é gerenciar informações sobre autores e livros, permitindo a consulta de autores que estavam vivos em um determinado ano e a busca de livros por título e idioma.
Esse projeto faz parte da formação ```Oracle ONE```, uma parceria entre a Oracle e Alura.

## Tecnologias Utilizadas

- **Java**: Linguagem de programação utilizada para desenvolver a aplicação.
- **Spring Boot**: Framework utilizado para criar a aplicação de forma simplificada e rápida.
- **Maven**: Ferramenta de automação de compilação e gerenciamento de dependências.
- **JPA (Java Persistence API)**: Utilizada para a persistência de dados.
- **H2 Database**: Banco de dados em memória utilizado para testes.
- **PostgreSQL**: Banco de dados relacional utilizado.

## Tempo de Desenvolvimento

O projeto foi desenvolvido em aproximadamente 4 horas. Melhorias serão adicionadas depois.

## Estrutura do Projeto

### Repositórios

- `IBookRepository`: Interface responsável pela comunicação com a base de dados para operações relacionadas aos livros.
- `IAuthorRepository`: Interface responsável pela comunicação com a base de dados para operações relacionadas aos autores.

### Serviços

- `AuthorService`: Classe de serviço que contém a lógica de negócios relacionada aos autores.
- `BookService`: Classe de serviço que contém a lógica de negócios relacionada aos livros.

## API de Livros

A aplicação utiliza uma API de livros [Gutendex](https://gutendex.com/) para obter informações adicionais sobre os livros cadastrados. A integração com essa API permite enriquecer os dados disponíveis na aplicação.

## Como Executar

Para executar a aplicação, siga os passos abaixo:

1. Clone o repositório:
    ```sh
    git clone https://github.com/joaopedrodevl/literalura.git
    ```

2. Navegue até o diretório do projeto:
    ```sh
    cd literalura
    ```

3. Execute a aplicação utilizando o Maven:
    ```sh
    mvn spring-boot:run
    ```

