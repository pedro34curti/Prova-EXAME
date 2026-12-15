package br.com.exame.gestao.service;
import br.com.exame.gestao.domain.*;
import br.com.exame.gestao.dto.*;
import br.com.exame.gestao.exception.*;
import br.com.exame.gestao.repository.*;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.*;
@Service
@Transactional
public class EquipamentoService {
 private final EquipamentoRepository repo; private final CategoriaRepository categorias;
 public EquipamentoService(EquipamentoRepository repo,CategoriaRepository categorias){this.repo=repo;this.categorias=categorias;}
 public EquipamentoResponse criar(EquipamentoRequest r){
  if(repo.existsByPatrimonioIgnoreCase(r.patrimonio().trim()))throw new RegraNegocioException("Patrimônio já cadastrado.");
  return EquipamentoResponse.from(repo.save(new Equipamento(r.patrimonio().trim(),r.nome().trim(),r.descricao(),r.status(),categoria(r.categoriaId()))));
 }
 @Transactional(readOnly=true) public List<EquipamentoResponse> listar(StatusEquipamento status,Long categoriaId){
  List<Equipamento> lista;
  if(status!=null && categoriaId!=null)lista=repo.findByStatusAndCategoriaId(status,categoriaId);
  else if(status!=null)lista=repo.findByStatus(status);
  else if(categoriaId!=null)lista=repo.findByCategoriaId(categoriaId);
  else lista=repo.findAll();
  return lista.stream().map(EquipamentoResponse::from).toList();
 }
 @Transactional(readOnly=true) public EquipamentoResponse buscar(Long id){return EquipamentoResponse.from(obter(id));}
 public EquipamentoResponse atualizar(Long id,EquipamentoRequest r){
  Equipamento e=obter(id);
  if(repo.existsByPatrimonioIgnoreCase(r.patrimonio().trim())&&!e.getPatrimonio().equalsIgnoreCase(r.patrimonio().trim()))throw new RegraNegocioException("Patrimônio já cadastrado.");
  e.atualizar(r.patrimonio().trim(),r.nome().trim(),r.descricao(),r.status(),categoria(r.categoriaId()));
  return EquipamentoResponse.from(repo.save(e));
 }
 public EquipamentoResponse alterarStatus(Long id,StatusRequest r){Equipamento e=obter(id);e.alterarStatus(r.status());return EquipamentoResponse.from(repo.save(e));}
 public void excluir(Long id){repo.delete(obter(id));}
 private Equipamento obter(Long id){return repo.findById(id).orElseThrow(()->new RecursoNaoEncontradoException("Equipamento não encontrado: "+id));}
 private Categoria categoria(Long id){return categorias.findById(id).orElseThrow(()->new RecursoNaoEncontradoException("Categoria não encontrada: "+id));}
}
