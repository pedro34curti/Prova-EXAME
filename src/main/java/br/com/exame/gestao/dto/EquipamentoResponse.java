package br.com.exame.gestao.dto;
import br.com.exame.gestao.domain.Equipamento;
import br.com.exame.gestao.domain.StatusEquipamento;
public record EquipamentoResponse(Long id,String patrimonio,String nome,String descricao,
 StatusEquipamento status,CategoriaResumo categoria) {
 public static EquipamentoResponse from(Equipamento e){return new EquipamentoResponse(e.getId(),e.getPatrimonio(),
  e.getNome(),e.getDescricao(),e.getStatus(),CategoriaResumo.from(e.getCategoria()));}
}
