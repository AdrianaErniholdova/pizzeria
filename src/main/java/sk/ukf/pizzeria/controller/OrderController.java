package sk.ukf.pizzeria.controller;

import jakarta.validation.Valid;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
import sk.ukf.pizzeria.config.UserPrincipal;
import sk.ukf.pizzeria.dto.cart.CartDto;
import sk.ukf.pizzeria.dto.order.CheckoutForm;
import sk.ukf.pizzeria.entity.Address;
import sk.ukf.pizzeria.exception.BusinessRuleException;
import sk.ukf.pizzeria.service.AddressService;
import sk.ukf.pizzeria.service.CartService;
import sk.ukf.pizzeria.service.OrderService;

import java.util.List;

@Controller
@RequestMapping("/orders")
public class OrderController {

    private final OrderService orderService;
    private final CartService cartService;
    private final AddressService addressService;

    public OrderController(OrderService orderService, CartService cartService, AddressService addressService) {
        this.orderService = orderService;
        this.cartService = cartService;
        this.addressService = addressService;
    }

    @GetMapping
    public String showOrders(@AuthenticationPrincipal UserPrincipal principal, Model model) {
        model.addAttribute("orders", orderService.findOrders(principal.getId()));
        return "orders/list";
    }

    @GetMapping("/checkout")
    public String showCheckout(@AuthenticationPrincipal UserPrincipal principal,
                               Model model,
                               RedirectAttributes redirectAttributes) {
        CartDto cart = cartService.getCart(principal.getId());

        if (cart.isEmpty()) {
            redirectAttributes.addFlashAttribute("cartError", "Košík je prázdny.");
            return "redirect:/cart";
        }

        List<Address> addresses = addressService.findAddresses(principal.getId());

        CheckoutForm form = new CheckoutForm();
        addresses.stream()
                .filter(Address::isDefaultAddress)
                .findFirst()
                .ifPresent(address -> form.setAddressId(address.getId()));

        model.addAttribute("checkoutForm", form);
        model.addAttribute("cart", cart);
        model.addAttribute("addresses", addresses);
        return "orders/checkout";
    }

    @PostMapping
    public String createOrder(@AuthenticationPrincipal UserPrincipal principal,
                              @Valid @ModelAttribute("checkoutForm") CheckoutForm form,
                              BindingResult bindingResult,
                              Model model,
                              RedirectAttributes redirectAttributes) {

        if (bindingResult.hasErrors()) {
            model.addAttribute("cart", cartService.getCart(principal.getId()));
            model.addAttribute("addresses", addressService.findAddresses(principal.getId()));
            return "orders/checkout";
        }

        Long orderId;

        try {
            orderId = orderService.createOrder(principal.getId(), form);
        } catch (BusinessRuleException e) {
            redirectAttributes.addFlashAttribute("cartError", e.getMessage());
            return "redirect:/cart";
        }

        redirectAttributes.addFlashAttribute("orderSuccess", "Objednávka bola prijatá. Ďakujeme!");
        return "redirect:/orders/" + orderId;
    }

    @GetMapping("/{orderId}")
    public String showOrder(@PathVariable Long orderId, Model model) {
        model.addAttribute("order", orderService.findOrder(orderId));
        return "orders/detail";
    }

    @PostMapping("/{orderId}/cancel")
    public String cancelOrder(@PathVariable Long orderId, RedirectAttributes redirectAttributes) {
        try {
            orderService.cancelOrder(orderId);
            redirectAttributes.addFlashAttribute("orderSuccess", "Objednávka bola zrušená.");
        } catch (BusinessRuleException e) {
            redirectAttributes.addFlashAttribute("orderError", e.getMessage());
        }

        return "redirect:/orders/" + orderId;
    }
}
