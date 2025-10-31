package security.demo.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import security.demo.produto.Produto;

public interface ProdutoRepository extends JpaRepository<Produto, Long> {
}
