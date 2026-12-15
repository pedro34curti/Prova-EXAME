package br.com.exame.gestao.repository;
import br.com.exame.gestao.domain.*;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
public interface EquipamentoRepository extends JpaRepository<Equipamento,Long> {
    boolean existsByPatrimonioIgnoreCase(String patrimonio);
    List<Equipamento> findByStatus(StatusEquipamento status);
    List<Equipamento> findByCategoriaId(Long categoriaId);
    List<Equipamento> findByStatusAndCategoriaId(StatusEquipamento status, Long categoriaId);
}
