package br.com.gustavosenra.baozistore.repository;
import org.springframework.data.jpa.repository.JpaRepository;
import br.com.gustavosenra.baozistore.model.Pedido;
public interface PedidoRepository extends JpaRepository<Pedido,Long> {}