package br.com.gustavosenra.baozistore.controller;
import java.util.List;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import jakarta.validation.Valid;
import br.com.gustavosenra.baozistore.model.Produto;
import br.com.gustavosenra.baozistore.repository.ProdutoRepository;
@RestController @RequestMapping("/api/produtos")
public class ProdutoController {
 private final ProdutoRepository repository;
 public ProdutoController(ProdutoRepository repository) { this.repository=repository; }
 @PostMapping public ResponseEntity<Produto> criar(@Valid @RequestBody Produto item) { item.setId(null); return ResponseEntity.status(201).body(repository.save(item)); }
 @GetMapping public List<Produto> listar() { return repository.findAll(); }
 @GetMapping("/{id}") public ResponseEntity<Produto> buscar(@PathVariable Long id) { return repository.findById(id).map(ResponseEntity::ok).orElseGet(() -> ResponseEntity.notFound().build()); }
 @PutMapping("/{id}") public ResponseEntity<Produto> atualizar(@PathVariable Long id,@Valid @RequestBody Produto dados) { return repository.findById(id).map(atual -> { atual.setNome(dados.getNome()); atual.setPreco(dados.getPreco()); atual.setEstoque(dados.getEstoque()); return ResponseEntity.ok(repository.save(atual)); }).orElseGet(() -> ResponseEntity.notFound().build()); }
 @DeleteMapping("/{id}") public ResponseEntity<Void> excluir(@PathVariable Long id) { if(!repository.existsById(id)) return ResponseEntity.notFound().build(); repository.deleteById(id); return ResponseEntity.noContent().build(); }
}