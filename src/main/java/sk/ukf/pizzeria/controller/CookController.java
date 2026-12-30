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
@RequestMapping("/cook")
public class CookController {

    private final OrderProcessingService processingService;

    public CookController(OrderProcessingService processingService) {
        this.processingService = processingService;
    }

    @GetMapping
    public String showDashboard(@AuthenticationPrincipal UserPrincipal principal, Model model) {
        model.addAttribute("board", processingService.getCookBoard(principal.getId()));
        return "cook/dashboard";
    }

    @GetMapping("/orders")
    public String showBoard(@AuthenticationPrincipal UserPrincipal principal, Model model) {
        model.addAttribute("board", processingService.getCookBoard(principal.getId()));
        return "cook/orders";
    }

    @GetMapping("/board")
    public String showBoardFragment(@AuthenticationPrincipal UserPrincipal principal, Model model) {
        model.addAttribute("board", processingService.getCookBoard(principal.getId()));
        return "cook/board :: board";
    }

    @PostMapping("/orders/{orderId}/take")
    public String takeOrder(@AuthenticationPrincipal UserPrincipal principal,
                            @PathVariable Long orderId,
                            RedirectAttributes redirectAttributes) {
        try {
            processingService.takeOrder(principal.getId(), orderId);
            redirectAttributes.addFlashAttribute("boardSuccess", "Objednávku ste prevzali.");
        } catch (BusinessRuleException e) {
            redirectAttributes.addFlashAttribute("boardError", e.getMessage());
        }

        return "redirect:/cook/orders";
    }

    @PostMapping("/orders/{orderId}/ready")
    public String finishPreparation(@AuthenticationPrincipal UserPrincipal principal,
                                    @PathVariable Long orderId,
                                    RedirectAttributes redirectAttributes) {
        try {
            processingService.finishPreparation(principal.getId(), orderId);
            redirectAttributes.addFlashAttribute("boardSuccess", "Objednávka je pripravená na rozvoz.");
        } catch (BusinessRuleException e) {
            redirectAttributes.addFlashAttribute("boardError", e.getMessage());
        }

        return "redirect:/cook/orders";
    }
}