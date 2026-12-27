package sk.ukf.pizzeria.repository;

import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import sk.ukf.pizzeria.entity.Pizza;

import java.util.List;
import java.util.Optional;

public interface PizzaRepository extends JpaRepository<Pizza, Long> {

    @EntityGraph(attributePaths = {"tags", "variants", "variants.pizzaSize"})
    @Query("""
            SELECT DISTINCT p FROM Pizza p
            LEFT JOIN p.tags t
            WHERE p.deletedAt IS NULL
              AND (:query IS NULL OR LOWER(p.name) LIKE LOWER(CONCAT('%', :query, '%')))
              AND (:tagSlug IS NULL OR t.slug = :tagSlug)
            ORDER BY p.name
            """)
    List<Pizza> searchOffer(@Param("query") String query, @Param("tagSlug") String tagSlug);

    @EntityGraph(attributePaths = {"ingredients", "tags", "variants", "variants.pizzaSize"})
    Optional<Pizza> findBySlugAndDeletedAtIsNull(String slug);

    @EntityGraph(attributePaths = {"ingredients", "tags", "variants", "variants.pizzaSize"})
    @Query("SELECT p FROM Pizza p WHERE p.id = :id")
    Optional<Pizza> findDetailById(@Param("id") Long id);

    @EntityGraph(attributePaths = {"tags", "variants", "variants.pizzaSize"})
    List<Pizza> findByDeletedAtIsNullOrderByNameAsc();

    @EntityGraph(attributePaths = {"tags", "variants", "variants.pizzaSize"})
    List<Pizza> findByDeletedAtIsNotNullOrderByNameAsc();

    boolean existsBySlug(String slug);

    boolean existsByNameIgnoreCaseAndDeletedAtIsNull(String name);

    boolean existsByNameIgnoreCaseAndDeletedAtIsNullAndIdNot(String name, Long id);

    @Query("""
            SELECT COUNT(p) > 0 FROM Pizza p JOIN p.ingredients i
            WHERE i.id = :ingredientId AND p.deletedAt IS NULL
            """)
    boolean existsActiveByIngredientId(@Param("ingredientId") Long ingredientId);
}
