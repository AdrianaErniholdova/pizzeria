package sk.ukf.pizzeria.config;

import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Component;
import sk.ukf.pizzeria.repository.CustomerOrderRepository;

@Component
public class OrderPermission {

    private final CustomerOrderRepository orderRepository;

    public OrderPermission(CustomerOrderRepository orderRepository) {
        this.orderRepository = orderRepository;
    }

    public boolean checkOwner(Long orderId, Authentication authentication) {
        validateOrderId(orderId);

        Long userId = getUserId(authentication);

        if (!isOwner(orderId, userId)) {
            throw new AccessDeniedException("Nemáte oprávnenie zobraziť túto objednávku.");
        }

        return true;
    }

    private void validateOrderId(Long orderId) {
        if (orderId == null) {
            throw new AccessDeniedException("Neplatná objednávka.");
        }
    }

    private boolean isOwner(Long orderId, Long userId) {
        if (userId == null) {
            return false;
        }
        return orderRepository.existsByIdAndCustomerId(orderId, userId);
    }

    private Long getUserId(Authentication authentication) {
        if (authentication == null ||
                !(authentication.getPrincipal() instanceof UserPrincipal principal)) {
            return null;
        }
        return principal.getId();
    }
}
