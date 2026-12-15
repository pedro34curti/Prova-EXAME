package br.com.exame.gestao.dto;
import br.com.exame.gestao.domain.Categoria;
public record CategoriaResponse(Long id,String nome,String descricao) {
    public static CategoriaResponse from(Categoria c){return new CategoriaResponse(c.getId(),c.getNome(),c.getDescricao());}
}
