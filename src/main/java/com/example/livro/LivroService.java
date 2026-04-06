package com.example.livro;

import java.util.List;
import java.util.stream.Collectors;

public class LivroService {

    private LivroRepository repository = new LivroRepository();

    public List<Livro> listarTodos() {
        return repository.listarTodos();
    }

    public Livro buscarPorId(int id) {
        return repository.buscarPorId(id);
    }

    public List<Livro> filtrarPorGenero(String genero) {
        return repository.listarTodos()
                .stream()
                .filter(l -> l.getGenero().equalsIgnoreCase(genero))
                .collect(Collectors.toList());
    }

    public List<Livro> ordenarPorTitulo() {
        return repository.listarTodos()
                .stream()
                .sorted((a, b) -> a.getTitulo().compareToIgnoreCase(b.getTitulo()))
                .collect(Collectors.toList());
    }

    public List<Livro> ordenarPorNota() {
        return repository.listarTodos()
                .stream()
                .sorted((a, b) -> Double.compare(b.getNota(), a.getNota()))
                .collect(Collectors.toList());
    }

    public List<Livro> paginar(int pagina, int tamanho) {
        int inicio = pagina * tamanho;
        int fim = Math.min(inicio + tamanho, repository.listarTodos().size());

        return repository.listarTodos().subList(inicio, fim);
    }
    public boolean deletar(int id) {
        return repository.deletar(id);
    }
}