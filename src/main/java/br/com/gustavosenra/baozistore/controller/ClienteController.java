package br.com.gustavosenra.baozistore.controller;
import java.util.List;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import jakarta.validation.Valid;
import br.com.gustavosenra.baozistore.model.Cliente;
import br.com.gustavosenra.baozistore.repository.ClienteRepository;
@RestController @RequestMapping("/api/clientes")
public class ClienteController {
 private final ClienteRepository repository;
 public ClienteController(ClienteRepository repository) { this.repository=repository; }
 @PostMapping public ResponseEntity<Cliente> criar(@Valid @RequestBody Cliente item) { item.setId(null); return ResponseEntity.status(201).body(repository.save(item)); }
 @GetMapping public List<Cliente> listar() { return repository.findAll(); }
 @GetMapping("/{id}") public ResponseEntity<Cliente> buscar(@PathVariable Long id) { return repository.findById(id).map(ResponseEntity::ok).orElseGet(() -> ResponseEntity.notFound().build()); }
 @PutMapping("/{id}") public ResponseEntity<Cliente> atualizar(@PathVariable Long id,@Valid @RequestBody Cliente dados) { return repository.findById(id).map(atual -> { atual.setNome(dados.getNome()); atual.setClienteDesde(dados.getClienteDesde()); return ResponseEntity.ok(repository.save(atual)); }).orElseGet(() -> ResponseEntity.notFound().build()); }
 @DeleteMapping("/{id}") public ResponseEntity<Void> excluir(@PathVariable Long id) { if(!repository.existsById(id)) return ResponseEntity.notFound().build(); repository.deleteById(id); return ResponseEntity.noContent().build(); }
}