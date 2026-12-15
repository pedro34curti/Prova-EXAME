package br.com.exame.gestao.dto;
import br.com.exame.gestao.domain.StatusEquipamento;
import jakarta.validation.constraints.NotNull;
public record StatusRequest(@NotNull StatusEquipamento status) {}
