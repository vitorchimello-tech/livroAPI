package com.example.livro;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/livros")
public class LivroController {

    private LivroService service = new LivroService();

    // ✅ Listar todos
    @GetMapping
    public List<Livro> listar() {
        return service.listarTodos();
    }

    // ✅ Buscar por ID
    @GetMapping("/{id}")
    public Livro buscarPorId(@PathVariable int id) {
        return service.buscarPorId(id);
    }

    // ✅ Filtrar por gênero
    @GetMapping("/genero")
    public List<Livro> filtrar(@RequestParam String genero) {
        return service.filtrarPorGenero(genero);
    }

    // ✅ Ordenar por título
    @GetMapping("/ordenar/titulo")
    public List<Livro> ordenarTitulo() {
        return service.ordenarPorTitulo();
    }

    // ✅ Ordenar por nota
    @GetMapping("/ordenar/nota")
    public List<Livro> ordenarNota() {
        return service.ordenarPorNota();
    }

    // ✅ Paginação
    @GetMapping("/paginacao")
    public List<Livro> paginar(
            @RequestParam int pagina,
            @RequestParam int tamanho) {
        return service.paginar(pagina, tamanho);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deletar(@PathVariable int id) {

        boolean removido = service.deletar(id);

        if (!removido) {
            return ResponseEntity.status(404).body("Livro não encontrado");
        }

        return ResponseEntity.ok("Livro deletado com sucesso");
    }

}