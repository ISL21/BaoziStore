
package br.com.baozistore.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import br.com.baozistore.model.Pedido;

// Repositório responsável pelos dados dos pedidos
public interface PedidoRepository extends JpaRepository<Pedido, Long> {

}
