package br.com.exame.gestao.dto;
import br.com.exame.gestao.domain.StatusEquipamento;
import jakarta.validation.constraints.*;
public record EquipamentoRequest(
 @NotBlank @Size(max=60) String patrimonio,
 @NotBlank @Size(min=3,max=100) String nome,
 @Size(max=255) String descricao,
 @NotNull StatusEquipamento status,
 @NotNull Long categoriaId) {}
