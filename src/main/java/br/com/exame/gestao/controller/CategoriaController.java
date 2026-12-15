package br.com.exame.gestao.controller;
import br.com.exame.gestao.dto.*;
import br.com.exame.gestao.service.CategoriaService;
import jakarta.validation.Valid;
import org.springframework.http.*;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import java.util.List;
@RestController @RequestMapping("/api/categorias")
public class CategoriaController {
 private final CategoriaService service;
 public CategoriaController(CategoriaService service){this.service=service;}
 @PostMapping @PreAuthorize("hasRole('ADMIN')") public ResponseEntity<CategoriaResponse> criar(@Valid @RequestBody CategoriaRequest r){return ResponseEntity.status(HttpStatus.CREATED).body(service.criar(r));}
 @GetMapping public List<CategoriaResponse> listar(){return service.listar();}
 @GetMapping("/{id}") public CategoriaResponse buscar(@PathVariable Long id){return service.buscar(id);}
 @PutMapping("/{id}") @PreAuthorize("hasRole('ADMIN')") public CategoriaResponse atualizar(@PathVariable Long id,@Valid @RequestBody CategoriaRequest r){return service.atualizar(id,r);}
 @DeleteMapping("/{id}") @PreAuthorize("hasRole('ADMIN')") public ResponseEntity<Void> excluir(@PathVariable Long id){service.excluir(id);return ResponseEntity.noContent().build();}
}
