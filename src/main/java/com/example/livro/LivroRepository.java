package com.example.livro;

import java.util.ArrayList;
import java.util.List;

public class LivroRepository {

    private List<Livro> livros = new ArrayList<>();

    public LivroRepository() {
        livros.add(new Livro(1, "Magico de Botas", "Pedro Cabral", 1849, "Romance", 9.5));
        livros.add(new Livro(2, "O Dia Depois de Ontem", "Marta Ecreria", 1049, "Auto ajuda", 9.0));
        livros.add(new Livro(3, "O padre e os Coroinhas", "Coroinha", 1909, "Documentario", 10.0));
        livros.add(new Livro(4, "Harry Potter", "J.K. Rowling", 1997, "Fantasia", 9.2));
        livros.add(new Livro(5, "Senhor dos Anéis", "Tolkien", 1954, "Fantasia", 9.7));
        livros.add(new Livro(6, "Gato de tamanco", "Platão", 2002, "Filosofia", 9.0));
        livros.add(new Livro(7, "Além das Paredes", "Dim", 1786, "Fisica", 4.5));
        livros.add(new Livro(8, "O Chamodo Zé", "Zé", 2012, "Documentario", 7.8));
        livros.add(new Livro(9, "Pai de Todes", "Pai", 2005, "Fantasia", 0.6));
        livros.add(new Livro(10, "Como Comer Mioso em 30segundos", "Preguiça", 2020, "Auto ajuda", 10.0));
    }

    public List<Livro> listarTodos() {
        return livros;
    }
    public boolean deletar(int id) {
        return livros.removeIf(l -> l.getId() == id);
    }


    public Livro buscarPorId(int id) {
        return livros.stream()
                .filter(l -> l.getId() == id)
                .findFirst()
                .orElse(null);
    }
}