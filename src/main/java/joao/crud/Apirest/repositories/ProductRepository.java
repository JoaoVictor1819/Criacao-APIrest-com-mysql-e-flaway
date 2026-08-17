package joao.crud.Apirest.repositories;

import joao.crud.Apirest.model.Product;
import org.springframework.data.jpa.repository.JpaRepository;


public interface ProductRepository extends JpaRepository<Product, Integer> {
}
