package br.com.gustavosenra.baozistore.repository;
import org.springframework.data.jpa.repository.JpaRepository;
import br.com.gustavosenra.baozistore.model.Cliente;
public interface ClienteRepository extends JpaRepository<Cliente,Long> {}