package br.com.alura.literalura.utils;

import java.io.IOException;

public class Display {
    public void display_menu() {
        System.out.println("Digite o número correspondente ao que deseja fazer:");
        System.out.println("1 - Buscar livro por título");
        System.out.println("2 - Listar livros cadastrados");
        System.out.println("3 - Listar autores cadastrados");
        System.out.println("4 - Listar autores vivos em determinado ano");
        System.out.println("5 - Listar livros em determinado idioma");
        System.out.println("0 - Sair");
    }
}
