package br.com.gustavosenra.baozistore.controller;
import java.util.List;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import jakarta.validation.Valid;
import br.com.gustavosenra.baozistore.model.Pedido;
import br.com.gustavosenra.baozistore.repository.*;
@RestController @RequestMapping("/api/pedidos")
public class PedidoController {
 private final PedidoRepository pedidos; private final ClienteRepository clientes; private final ProdutoRepository produtos;
 public PedidoController(PedidoRepository p, ClienteRepository c, ProdutoRepository pr){pedidos=p;clientes=c;produtos=pr;}
 @PostMapping public ResponseEntity<?> criar(@Valid @RequestBody Pedido pedido){
  if(pedido.getCliente()==null||pedido.getCliente().getId()==null||pedido.getProduto()==null||pedido.getProduto().getId()==null)return ResponseEntity.badRequest().body("Informe cliente.id e produto.id.");
  var c=clientes.findById(pedido.getCliente().getId()); var p=produtos.findById(pedido.getProduto().getId());
  if(c.isEmpty()||p.isEmpty())return ResponseEntity.badRequest().body("Cliente ou produto informado não existe.");
  pedido.setId(null);pedido.setCliente(c.get());pedido.setProduto(p.get());return ResponseEntity.status(201).body(pedidos.save(pedido));
 }
 @GetMapping public List<Pedido> listar(){return pedidos.findAll();}
 @GetMapping("/{id}") public ResponseEntity<Pedido> buscar(@PathVariable Long id){return pedidos.findById(id).map(ResponseEntity::ok).orElseGet(()->ResponseEntity.notFound().build());}
 @PutMapping("/{id}") public ResponseEntity<?> atualizar(@PathVariable Long id,@Valid @RequestBody Pedido dados){
  var op=pedidos.findById(id);if(op.isEmpty())return ResponseEntity.notFound().build();
  if(dados.getCliente()==null||dados.getCliente().getId()==null||dados.getProduto()==null||dados.getProduto().getId()==null)return ResponseEntity.badRequest().body("Informe cliente.id e produto.id.");
  var c=clientes.findById(dados.getCliente().getId());var p=produtos.findById(dados.getProduto().getId());if(c.isEmpty()||p.isEmpty())return ResponseEntity.badRequest().body("Cliente ou produto informado não existe.");
  var atual=op.get();atual.setCliente(c.get());atual.setProduto(p.get());atual.setQuantidade(dados.getQuantidade());return ResponseEntity.ok(pedidos.save(atual));
 }
 @DeleteMapping("/{id}") public ResponseEntity<Void> excluir(@PathVariable Long id){if(!pedidos.existsById(id))return ResponseEntity.notFound().build();pedidos.deleteById(id);return ResponseEntity.noContent().build();}
}