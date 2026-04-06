package com.example.livro;

public class Livro {

    private int id;
    private String titulo;
    private String autor;
    private int ano;
    private String genero;
    private double nota;

    public Livro(int id, String titulo, String autor, int ano, String genero, double nota) {
        this.id = id;
        this.titulo = titulo;
        this.autor = autor;
        this.ano = ano;
        this.genero = genero;
        this.nota = nota;
    }

    public int getId() {
        return id;
    }

    public String getTitulo() {
        return titulo;
    }

    public String getAutor() {
        return autor;
    }

    public int getAno() {
        return ano;
    }

    public String getGenero() {
        return genero;
    }

    public double getNota() {
        return nota;
    }
}