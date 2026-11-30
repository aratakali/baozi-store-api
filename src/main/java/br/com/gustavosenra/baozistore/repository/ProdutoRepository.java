package br.com.gustavosenra.baozistore.repository;
import org.springframework.data.jpa.repository.JpaRepository;
import br.com.gustavosenra.baozistore.model.Produto;
public interface ProdutoRepository extends JpaRepository<Produto,Long> {}