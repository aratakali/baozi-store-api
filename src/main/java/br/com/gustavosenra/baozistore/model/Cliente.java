package br.com.gustavosenra.baozistore.model;
import java.time.LocalDate;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
@Entity @Table(name="clientes")
public class Cliente {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
 @NotBlank @Size(max=120) @Column(nullable=false,length=120) private String nome;
 @NotNull @Column(name="cliente_desde",nullable=false) private LocalDate clienteDesde;
 public Cliente() {}
 public Long getId(){return id;} public void setId(Long id){this.id=id;}
 public String getNome(){return nome;} public void setNome(String nome){this.nome=nome;}
 public LocalDate getClienteDesde(){return clienteDesde;} public void setClienteDesde(LocalDate d){this.clienteDesde=d;}
}