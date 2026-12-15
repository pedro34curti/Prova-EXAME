package br.com.exame.gestao.dto;
import jakarta.validation.constraints.*;
public record CategoriaRequest(@NotBlank @Size(min=3,max=80) String nome, @Size(max=255) String descricao) {}
