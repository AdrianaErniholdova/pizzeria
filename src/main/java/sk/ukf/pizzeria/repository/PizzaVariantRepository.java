package sk.ukf.pizzeria.repository;

import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import sk.ukf.pizzeria.entity.PizzaVariant;

import java.util.Optional;

public interface PizzaVariantRepository extends JpaRepository<PizzaVariant, Long> {

    @EntityGraph(attributePaths = {"pizza", "pizzaSize"})
    @Query("""
            SELECT v FROM PizzaVariant v
            WHERE v.id = :id
              AND v.deletedAt IS NULL
              AND v.pizza.deletedAt IS NULL
              AND v.pizzaSize.deletedAt IS NULL
            """)
    Optional<PizzaVariant> findAvailableById(@Param("id") Long id);
}
