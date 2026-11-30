package br.com.gustavosenra.baozistore.model;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
@Entity @Table(name="pedidos")
public class Pedido {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
 @NotNull @ManyToOne(optional=false) @JoinColumn(name="cliente_id",nullable=false) private Cliente cliente;
 @NotNull @ManyToOne(optional=false) @JoinColumn(name="produto_id",nullable=false) private Produto produto;
 @NotNull @Min(1) @Column(nullable=false) private Integer quantidade;
 public Pedido() {}
 public Long getId(){return id;} public void setId(Long id){this.id=id;}
 public Cliente getCliente(){return cliente;} public void setCliente(Cliente c){this.cliente=c;}
 public Produto getProduto(){return produto;} public void setProduto(Produto p){this.produto=p;}
 public Integer getQuantidade(){return quantidade;} public void setQuantidade(Integer q){this.quantidade=q;}
}