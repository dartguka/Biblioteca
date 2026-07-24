package com.gustavomoura.library.repository;

import com.gustavomoura.library.entity.Livro;
import org.springframework.data.jpa.repository.JpaRepository;

public interface LivroRepository extends JpaRepository<Livro, Long> {
}
