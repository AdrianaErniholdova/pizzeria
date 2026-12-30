package sk.ukf.pizzeria.repository;

import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import sk.ukf.pizzeria.entity.CustomerOrder;
import sk.ukf.pizzeria.entity.User;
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

    @EntityGraph(attributePaths = "items")
    List<CustomerOrder> findByStatusOrderByCreatedAtAsc(OrderStatus status);

    @EntityGraph(attributePaths = "items")
    List<CustomerOrder> findByStatusAndCustomerIdNotOrderByCreatedAtAsc(OrderStatus status, Long customerId);

    @EntityGraph(attributePaths = "items")
    List<CustomerOrder> findByStatusAndCookIdOrderByCreatedAtAsc(OrderStatus status, Long cookId);

    @EntityGraph(attributePaths = "items")
    List<CustomerOrder> findByStatusAndCourierIdOrderByCreatedAtAsc(OrderStatus status, Long courierId);

    @Modifying(clearAutomatically = true)
    @Query("""
            UPDATE CustomerOrder o
            SET o.status = :newStatus, o.cook = :cook, o.updatedAt = :now
            WHERE o.id = :id AND o.status = :expectedStatus AND o.cook IS NULL
            """)
    int assignCook(@Param("id") Long id,
                   @Param("cook") User cook,
                   @Param("expectedStatus") OrderStatus expectedStatus,
                   @Param("newStatus") OrderStatus newStatus,
                   @Param("now") LocalDateTime now);

    @Modifying(clearAutomatically = true)
    @Query("""
            UPDATE CustomerOrder o
            SET o.status = :newStatus, o.updatedAt = :now
            WHERE o.id = :id AND o.status = :expectedStatus AND o.cook.id = :cookId
            """)
    int changeStatusByCook(@Param("id") Long id,
                           @Param("cookId") Long cookId,
                           @Param("expectedStatus") OrderStatus expectedStatus,
                           @Param("newStatus") OrderStatus newStatus,
                           @Param("now") LocalDateTime now);

    @Modifying(clearAutomatically = true)
    @Query("""
            UPDATE CustomerOrder o
            SET o.status = :newStatus, o.courier = :courier, o.updatedAt = :now
            WHERE o.id = :id AND o.status = :expectedStatus AND o.courier IS NULL
            """)
    int assignCourier(@Param("id") Long id,
                      @Param("courier") User courier,
                      @Param("expectedStatus") OrderStatus expectedStatus,
                      @Param("newStatus") OrderStatus newStatus,
                      @Param("now") LocalDateTime now);

    @Modifying(clearAutomatically = true)
    @Query("""
            UPDATE CustomerOrder o
            SET o.status = :newStatus, o.updatedAt = :now
            WHERE o.id = :id AND o.status = :expectedStatus AND o.courier.id = :courierId
            """)
    int changeStatusByCourier(@Param("id") Long id,
                              @Param("courierId") Long courierId,
                              @Param("expectedStatus") OrderStatus expectedStatus,
                              @Param("newStatus") OrderStatus newStatus,
                              @Param("now") LocalDateTime now);
}