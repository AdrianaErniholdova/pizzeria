package sk.ukf.pizzeria.controller;

import jakarta.validation.Valid;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
import sk.ukf.pizzeria.config.UserPrincipal;
import sk.ukf.pizzeria.dto.cart.AddToCartForm;
import sk.ukf.pizzeria.dto.cart.UpdateQuantityForm;
import sk.ukf.pizzeria.service.CartService;

@Controller
@RequestMapping("/cart")
public class CartController {

    private final CartService cartService;

    public CartController(CartService cartService) {
        this.cartService = cartService;
    }

    @GetMapping
    public String showCart(@AuthenticationPrincipal UserPrincipal principal, Model model) {
        model.addAttribute("cart", cartService.getCart(principal.getId()));
        return "cart/index";
    }

    @PostMapping("/items")
    public String addItem(@AuthenticationPrincipal UserPrincipal principal,
                          @Valid @ModelAttribute("addToCartForm") AddToCartForm form,
                          BindingResult bindingResult,
                          RedirectAttributes redirectAttributes) {

        if (bindingResult.hasErrors()) {
            redirectAttributes.addFlashAttribute("cartError", "Pizzu sa nepodarilo pridať do košíka.");
            return "redirect:/pizzas";
        }

        cartService.addItem(principal.getId(), form);

        redirectAttributes.addFlashAttribute("cartSuccess", "Pizza bola pridaná do košíka.");
        return "redirect:/cart";
    }

    @PostMapping("/items/{itemId}")
    public String updateQuantity(@PathVariable Long itemId,
                                 @Valid @ModelAttribute("updateQuantityForm") UpdateQuantityForm form,
                                 BindingResult bindingResult,
                                 RedirectAttributes redirectAttributes) {

        if (bindingResult.hasErrors()) {
            redirectAttributes.addFlashAttribute("cartError", "Množstvo musí byť od 1 do 20.");
            return "redirect:/cart";
        }

        cartService.updateQuantity(itemId, form);

        return "redirect:/cart";
    }

    @PostMapping("/items/{itemId}/delete")
    public String removeItem(@PathVariable Long itemId, RedirectAttributes redirectAttributes) {
        cartService.removeItem(itemId);

        redirectAttributes.addFlashAttribute("cartSuccess", "Položka bola odstránená z košíka.");
        return "redirect:/cart";
    }
}
