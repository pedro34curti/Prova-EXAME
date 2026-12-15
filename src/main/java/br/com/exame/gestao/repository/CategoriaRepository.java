package br.com.exame.gestao.repository;
import br.com.exame.gestao.domain.Categoria;
import org.springframework.data.jpa.repository.JpaRepository;
public interface CategoriaRepository extends JpaRepository<Categoria,Long> { boolean existsByNomeIgnoreCase(String nome); }
