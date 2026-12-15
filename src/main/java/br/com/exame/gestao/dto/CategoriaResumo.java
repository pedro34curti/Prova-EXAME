package br.com.exame.gestao.dto;
import br.com.exame.gestao.domain.Categoria;
public record CategoriaResumo(Long id,String nome) {
    public static CategoriaResumo from(Categoria c){return new CategoriaResumo(c.getId(),c.getNome());}
}
