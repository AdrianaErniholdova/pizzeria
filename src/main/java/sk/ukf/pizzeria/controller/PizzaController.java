package sk.ukf.pizzeria.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.ui.Model;
import sk.ukf.pizzeria.service.PizzaService;

@Controller
@RequestMapping("/pizzas")
public class PizzaController {

    private final PizzaService pizzaService;

    public PizzaController(PizzaService pizzaService) {
        this.pizzaService = pizzaService;
    }

    @GetMapping
    public String list(@RequestParam(required = false) String q,
                       @RequestParam(required = false) String tag,
                       Model model) {
        model.addAttribute("pizzas", pizzaService.searchOffer(q, tag));
        model.addAttribute("tags", pizzaService.getAllTags());
        model.addAttribute("q", q);
        model.addAttribute("selectedTag", tag);
        return "pizzas/list";
    }

    @GetMapping("/{slug}")
    public String detail(@PathVariable String slug, Model model) {
        model.addAttribute("pizza", pizzaService.getBySlug(slug));
        return "pizzas/detail";
    }
}
