package sk.ukf.pizzeria.repository;

import jakarta.persistence.LockModeType;
import org.springframework.data.jpa.repository.*;
import org.springframework.data.repository.query.Param;
import sk.ukf.pizzeria.entity.CustomerOrder;
import sk.ukf.pizzeria.enums.OrderStatus;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

public interface CustomerOrderRepository extends JpaRepository<CustomerOrder, Long> {

    @EntityGraph(attributePaths = "items")
    List<CustomerOrder> findByCustomerIdOrderByCreatedAtDesc(Long customerId);

    @EntityGraph(attributePaths = "items")
    @Query("SELECT o FROM CustomerOrder o WHERE o.id = :id")
    Optional<CustomerOrder> findDetailById(@Param("id") Long id);

    @Modifying(clearAutomatically = true)
    @Query("""
            UPDATE CustomerOrder o
            SET o.status = :newStatus, o.updatedAt = :now
            WHERE o.id = :id AND o.status = :expectedStatus
            """)
    int changeStatus(@Param("id") Long id,
                     @Param("expectedStatus") OrderStatus expectedStatus,
                     @Param("newStatus") OrderStatus newStatus,
                     @Param("now") LocalDateTime now);

    boolean existsByIdAndCustomerId(Long id, Long customerId);
}
