package sk.ukf.pizzeria.repository;

import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import sk.ukf.pizzeria.entity.Cart;

import java.util.Optional;

public interface CartRepository extends JpaRepository<Cart, Long> {

    @EntityGraph(attributePaths = {"items", "items.pizzaVariant", "items.pizzaVariant.pizza", "items.pizzaVariant.pizzaSize"})
    Optional<Cart> findByUserId(Long userId);
}
