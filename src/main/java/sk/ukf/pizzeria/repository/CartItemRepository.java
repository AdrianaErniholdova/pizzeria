package sk.ukf.pizzeria.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import sk.ukf.pizzeria.entity.CartItem;

public interface CartItemRepository extends JpaRepository<CartItem, Long> {

    boolean existsByIdAndCartUserId(Long id, Long userId);

    @Query("""
            SELECT COALESCE(SUM(i.quantity), 0) FROM CartItem i
            WHERE i.cart.user.id = :userId
              AND i.pizzaVariant.deletedAt IS NULL
              AND i.pizzaVariant.pizza.deletedAt IS NULL
              AND i.pizzaVariant.pizzaSize.deletedAt IS NULL
            """)
    long countUnitsByUserId(@Param("userId") Long userId);
}
