package sk.ukf.pizzeria.service;

import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import sk.ukf.pizzeria.dto.order.OrderDto;
import sk.ukf.pizzeria.dto.processing.CookBoardDto;
import sk.ukf.pizzeria.dto.processing.CourierBoardDto;
import sk.ukf.pizzeria.entity.CustomerOrder;
import sk.ukf.pizzeria.enums.OrderStatus;
import sk.ukf.pizzeria.exception.BusinessRuleException;
import sk.ukf.pizzeria.exception.ResourceNotFoundException;
import sk.ukf.pizzeria.repository.CustomerOrderRepository;
import sk.ukf.pizzeria.repository.UserRepository;

import java.time.LocalDateTime;
import java.util.List;

@Service
@Transactional(readOnly = true)
public class OrderProcessingService {

    private final CustomerOrderRepository orderRepository;
    private final UserRepository userRepository;

    public OrderProcessingService(CustomerOrderRepository orderRepository, UserRepository userRepository) {
        this.orderRepository = orderRepository;
        this.userRepository = userRepository;
    }

    @PreAuthorize("hasRole('COOK') and @userPermission.checkSelf(#cookId, authentication)")
    public CookBoardDto getCookBoard(Long cookId) {
        return new CookBoardDto(
                toDtos(orderRepository.findByStatusAndCustomerIdNotOrderByCreatedAtAsc(OrderStatus.NEW, cookId)),
                toDtos(orderRepository.findByStatusAndCookIdOrderByCreatedAtAsc(OrderStatus.IN_PREPARATION, cookId)),
                toDtos(orderRepository.findByStatusAndCookIdOrderByCreatedAtAsc(OrderStatus.READY, cookId))
        );
    }

    @Transactional
    @PreAuthorize("hasRole('COOK') and @userPermission.checkSelf(#cookId, authentication)")
    public void takeOrder(Long cookId, Long orderId) {
        ensureOrderExists(orderId);
        ensureNotOwnOrder(cookId, orderId);

        int changed = orderRepository.assignCook(orderId, userRepository.getReferenceById(cookId),
                OrderStatus.NEW, OrderStatus.IN_PREPARATION, LocalDateTime.now());

        if (changed == 0) {
            throw new BusinessRuleException("Objednávku už prevzal iný kuchár alebo ju zákazník zrušil.");
        }
    }

    @Transactional
    @PreAuthorize("hasRole('COOK') and @userPermission.checkSelf(#cookId, authentication)")
    public void finishPreparation(Long cookId, Long orderId) {
        ensureOrderExists(orderId);

        int changed = orderRepository.changeStatusByCook(orderId, cookId,
                OrderStatus.IN_PREPARATION, OrderStatus.READY, LocalDateTime.now());

        if (changed == 0) {
            throw new BusinessRuleException("Túto objednávku nemôžete označiť ako pripravenú.");
        }
    }

    @PreAuthorize("hasRole('COURIER') and @userPermission.checkSelf(#courierId, authentication)")
    public CourierBoardDto getCourierBoard(Long courierId) {
        return new CourierBoardDto(
                toDtos(orderRepository.findByStatusAndCustomerIdNotOrderByCreatedAtAsc(OrderStatus.READY, courierId)),
                toDtos(orderRepository.findByStatusAndCourierIdOrderByCreatedAtAsc(OrderStatus.OUT_FOR_DELIVERY, courierId))
        );
    }

    @Transactional
    @PreAuthorize("hasRole('COURIER') and @userPermission.checkSelf(#courierId, authentication)")
    public void takeDelivery(Long courierId, Long orderId) {
        ensureOrderExists(orderId);
        ensureNotOwnOrder(courierId, orderId);

        int changed = orderRepository.assignCourier(orderId, userRepository.getReferenceById(courierId),
                OrderStatus.READY, OrderStatus.OUT_FOR_DELIVERY, LocalDateTime.now());

        if (changed == 0) {
            throw new BusinessRuleException("Objednávku už prevzal iný kuriér alebo nie je pripravená.");
        }
    }

    @Transactional
    @PreAuthorize("hasRole('COURIER') and @userPermission.checkSelf(#courierId, authentication)")
    public void markDelivered(Long courierId, Long orderId) {
        ensureOrderExists(orderId);

        int changed = orderRepository.changeStatusByCourier(orderId, courierId,
                OrderStatus.OUT_FOR_DELIVERY, OrderStatus.DELIVERED, LocalDateTime.now());

        if (changed == 0) {
            throw new BusinessRuleException("Túto objednávku nemôžete označiť ako doručenú.");
        }
    }

    private void ensureOrderExists(Long orderId) {
        if (!orderRepository.existsById(orderId)) {
            throw new ResourceNotFoundException("Objednávka neexistuje.");
        }
    }

    private void ensureNotOwnOrder(Long workerId, Long orderId) {
        if (orderRepository.existsByIdAndCustomerId(orderId, workerId)) {
            throw new BusinessRuleException("Vlastnú objednávku nemôžete spracovať.");
        }
    }

    private List<OrderDto> toDtos(List<CustomerOrder> orders) {
        return orders.stream().map(OrderDto::from).toList();
    }
}