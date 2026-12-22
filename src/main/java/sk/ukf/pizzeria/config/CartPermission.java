package sk.ukf.pizzeria.config;

import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Component;
import sk.ukf.pizzeria.repository.CartItemRepository;

@Component
public class CartPermission {

    private final CartItemRepository cartItemRepository;

    public CartPermission(CartItemRepository cartItemRepository) {
        this.cartItemRepository = cartItemRepository;
    }

    public boolean checkOwner(Long itemId, Authentication authentication) {
        validateItemId(itemId);

        Long userId = getUserId(authentication);

        if (!isOwner(itemId, userId)) {
            throw new AccessDeniedException("Nemáte oprávnenie upravovať túto položku košíka.");
        }

        return true;
    }

    private void validateItemId(Long itemId) {
        if (itemId == null) {
            throw new AccessDeniedException("Neplatná položka košíka.");
        }
    }

    private boolean isOwner(Long itemId, Long userId) {
        if (userId == null) {
            return false;
        }
        return cartItemRepository.existsByIdAndCartUserId(itemId, userId);
    }

    private Long getUserId(Authentication authentication) {
        if (authentication == null ||
                !(authentication.getPrincipal() instanceof UserPrincipal principal)) {
            return null;
        }
        return principal.getId();
    }
}
