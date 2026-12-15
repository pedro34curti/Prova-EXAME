package br.com.exame.gestao.service;
import br.com.exame.gestao.domain.Categoria;
import br.com.exame.gestao.dto.*;
import br.com.exame.gestao.exception.*;
import br.com.exame.gestao.repository.*;
import org.springframework.stereotype.Service;
import java.util.List;
@Service
public class CategoriaService {
 private final CategoriaRepository repo; private final EquipamentoRepository equipamentos;
 public CategoriaService(CategoriaRepository repo,EquipamentoRepository equipamentos){this.repo=repo;this.equipamentos=equipamentos;}
 public CategoriaResponse criar(CategoriaRequest r){
  if(repo.existsByNomeIgnoreCase(r.nome().trim()))throw new RegraNegocioException("Já existe categoria com esse nome.");
  return CategoriaResponse.from(repo.save(new Categoria(r.nome().trim(),r.descricao())));
 }
 public List<CategoriaResponse> listar(){return repo.findAll().stream().map(CategoriaResponse::from).toList();}
 public CategoriaResponse buscar(Long id){return CategoriaResponse.from(obter(id));}
 public CategoriaResponse atualizar(Long id,CategoriaRequest r){
  Categoria c=obter(id);
  if(repo.existsByNomeIgnoreCase(r.nome().trim()) && !c.getNome().equalsIgnoreCase(r.nome().trim()))throw new RegraNegocioException("Já existe categoria com esse nome.");
  c.atualizar(r.nome().trim(),r.descricao());return CategoriaResponse.from(repo.save(c));
 }
 public void excluir(Long id){
  Categoria c=obter(id);
  if(!equipamentos.findByCategoriaId(id).isEmpty())throw new RegraNegocioException("Não é possível excluir categoria que possui equipamentos.");
  repo.delete(c);
 }
 private Categoria obter(Long id){return repo.findById(id).orElseThrow(()->new RecursoNaoEncontradoException("Categoria não encontrada: "+id));}
}
