package br.edu.fpo.Backend_SGC.repositories.produtos;

import br.edu.fpo.Backend_SGC.entities.produtos.ProductEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface IProductRepository extends JpaRepository<ProductEntity, Long> {
}
