
package br.com.baozistore.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import br.com.baozistore.model.Produto;

// Repositório responsável pelos dados dos produtos
public interface ProdutoRepository extends JpaRepository<Produto, Long> {

}
