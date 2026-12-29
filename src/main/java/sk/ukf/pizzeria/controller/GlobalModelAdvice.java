package sk.ukf.pizzeria.controller;

import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ModelAttribute;
import sk.ukf.pizzeria.config.UserPrincipal;
import sk.ukf.pizzeria.service.CartService;

@ControllerAdvice
public class GlobalModelAdvice {

    private final CartService cartService;

    public GlobalModelAdvice(CartService cartService) {
        this.cartService = cartService;
    }

    @ModelAttribute("cartCount")
    public Long cartCount(@AuthenticationPrincipal UserPrincipal principal) {
        if (principal == null || !isCustomer(principal)) {
            return null;
        }
        try {
            return cartService.countUnits(principal.getId());
        } catch (RuntimeException e) {
            return null;
        }
    }

    private boolean isCustomer(UserPrincipal principal) {
        return principal.getAuthorities().stream()
                .anyMatch(authority -> authority.getAuthority().equals("ROLE_CUSTOMER"));
    }
}