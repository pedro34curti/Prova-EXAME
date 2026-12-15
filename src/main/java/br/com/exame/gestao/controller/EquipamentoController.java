package br.com.exame.gestao.controller;
import br.com.exame.gestao.domain.StatusEquipamento;
import br.com.exame.gestao.dto.*;
import br.com.exame.gestao.service.EquipamentoService;
import jakarta.validation.Valid;
import org.springframework.http.*;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import java.util.List;
@RestController @RequestMapping("/api/equipamentos")
public class EquipamentoController {
 private final EquipamentoService service;
 public EquipamentoController(EquipamentoService service){this.service=service;}
 @PostMapping @PreAuthorize("hasRole('ADMIN')") public ResponseEntity<EquipamentoResponse> criar(@Valid @RequestBody EquipamentoRequest r){return ResponseEntity.status(HttpStatus.CREATED).body(service.criar(r));}
 @GetMapping public List<EquipamentoResponse> listar(@RequestParam(required=false) StatusEquipamento status,@RequestParam(required=false) Long categoriaId){return service.listar(status,categoriaId);}
 @GetMapping("/{id}") public EquipamentoResponse buscar(@PathVariable Long id){return service.buscar(id);}
 @PutMapping("/{id}") @PreAuthorize("hasRole('ADMIN')") public EquipamentoResponse atualizar(@PathVariable Long id,@Valid @RequestBody EquipamentoRequest r){return service.atualizar(id,r);}
 @PatchMapping("/{id}/status") @PreAuthorize("hasRole('ADMIN')") public EquipamentoResponse alterarStatus(@PathVariable Long id,@Valid @RequestBody StatusRequest r){return service.alterarStatus(id,r);}
 @DeleteMapping("/{id}") @PreAuthorize("hasRole('ADMIN')") public ResponseEntity<Void> excluir(@PathVariable Long id){service.excluir(id);return ResponseEntity.noContent().build();}
}
