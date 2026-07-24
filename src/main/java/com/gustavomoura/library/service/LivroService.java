package com.gustavomoura.library.service;

import com.gustavomoura.library.entity.Livro;
import com.gustavomoura.library.exception.ResourceNotFoundException;
import com.gustavomoura.library.repository.LivroRepository;

import java.util.List;

import org.springframework.stereotype.Service;

@Service
public class LivroService {

    private final LivroRepository repository;

    public LivroService(LivroRepository repository) {
        this.repository = repository;
    }

    public List<Livro> findAll() {
        return repository.findAll();
    }

    public Livro findById(Long id) {
        return repository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Livro não encontrado. Id: " + id));
    }

    public Livro insert(Livro livro) {
        return repository.save(livro);
    }

    public Livro update(Long id, Livro livro) {
        Livro entity = findById(id);

        entity.setTitulo(livro.getTitulo());
        entity.setAutor(livro.getAutor());

        return repository.save(entity);
    }

    public void delete(Long id) {

        Livro livro = findById(id);

        repository.delete(livro);
    }
}
