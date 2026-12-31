package sk.ukf.pizzeria.controller;

import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
import sk.ukf.pizzeria.config.UserPrincipal;
import sk.ukf.pizzeria.exception.BusinessRuleException;
import sk.ukf.pizzeria.service.OrderProcessingService;

@Controller
@RequestMapping("/courier")
public class CourierController {

    private final OrderProcessingService processingService;

    public CourierController(OrderProcessingService processingService) {
        this.processingService = processingService;
    }

    @GetMapping
    public String showDashboard(@AuthenticationPrincipal UserPrincipal principal, Model model) {
        model.addAttribute("board", processingService.getCourierBoard(principal.getId()));
        return "courier/dashboard";
    }

    @GetMapping("/orders")
    public String showBoard(@AuthenticationPrincipal UserPrincipal principal, Model model) {
        model.addAttribute("board", processingService.getCourierBoard(principal.getId()));
        return "courier/orders";
    }

    @GetMapping("/board")
    public String showBoardFragment(@AuthenticationPrincipal UserPrincipal principal, Model model) {
        model.addAttribute("board", processingService.getCourierBoard(principal.getId()));
        return "courier/board :: board";
    }

    @PostMapping("/orders/{orderId}/take")
    public String takeDelivery(@AuthenticationPrincipal UserPrincipal principal,
                               @PathVariable Long orderId,
                               RedirectAttributes redirectAttributes) {
        try {
            processingService.takeDelivery(principal.getId(), orderId);
            redirectAttributes.addFlashAttribute("boardSuccess", "Objednávku ste prevzali na rozvoz.");
        } catch (BusinessRuleException e) {
            redirectAttributes.addFlashAttribute("boardError", e.getMessage());
        }

        return "redirect:/courier/orders";
    }

    @PostMapping("/orders/{orderId}/delivered")
    public String markDelivered(@AuthenticationPrincipal UserPrincipal principal,
                                @PathVariable Long orderId,
                                RedirectAttributes redirectAttributes) {
        try {
            processingService.markDelivered(principal.getId(), orderId);
            redirectAttributes.addFlashAttribute("boardSuccess", "Objednávka bola označená ako doručená.");
        } catch (BusinessRuleException e) {
            redirectAttributes.addFlashAttribute("boardError", e.getMessage());
        }

        return "redirect:/courier/orders";
    }
}