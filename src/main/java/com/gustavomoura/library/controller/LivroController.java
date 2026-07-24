package com.gustavomoura.library.controller;


import com.gustavomoura.library.entity.Livro;
import com.gustavomoura.library.service.LivroService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/livros")
public class LivroController {

    private final LivroService service;

    public LivroController(LivroService service) {
        this.service = service;
    }

    @GetMapping
    public List<Livro> findAll() {
        return service.findAll();
    }

    @GetMapping("/{id}")
    public Livro findById(@PathVariable Long id) {
        return service.findById(id);
    }

    @PostMapping
    public Livro insert(@RequestBody Livro livro) {
        return service.insert(livro);
    }

    @PutMapping
    public Livro update(@PathVariable Long id, @RequestBody Livro livro) {
        return service.update(id, livro);
    }

    @DeleteMapping
    public void delete(@PathVariable Long id)   {
        service.delete(id);
    }
}
