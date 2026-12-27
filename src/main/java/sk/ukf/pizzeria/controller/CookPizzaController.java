package sk.ukf.pizzeria.controller;

import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.WebDataBinder;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.InitBinder;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
import sk.ukf.pizzeria.dto.offer.PizzaForm;
import sk.ukf.pizzeria.exception.FormFieldException;
import sk.ukf.pizzeria.service.PizzaManagementService;

import java.beans.PropertyEditorSupport;
import java.math.BigDecimal;

@Controller
@RequestMapping("/cook/pizzas")
public class CookPizzaController {

    private final PizzaManagementService pizzaService;

    public CookPizzaController(PizzaManagementService pizzaService) {
        this.pizzaService = pizzaService;
    }

    @InitBinder
    public void initBinder(WebDataBinder binder) {
        binder.registerCustomEditor(BigDecimal.class, new PropertyEditorSupport() {
            @Override
            public void setAsText(String text) {
                if (text == null || text.isBlank()) {
                    setValue(null);
                } else {
                    setValue(new BigDecimal(text.trim().replace(',', '.')));
                }
            }
        });
    }

    @GetMapping
    public String showPizzas(Model model) {
        model.addAttribute("pizzas", pizzaService.findActivePizzas());
        model.addAttribute("retiredPizzas", pizzaService.findRetiredPizzas());
        return "cook/pizzas/list";
    }

    @GetMapping("/new")
    public String showNewForm(Model model) {
        model.addAttribute("pizzaForm", pizzaService.newForm());
        fillFormPage(model);
        return "cook/pizzas/form";
    }

    @PostMapping
    public String createPizza(@Valid @ModelAttribute("pizzaForm") PizzaForm form,
                              BindingResult bindingResult,
                              Model model,
                              RedirectAttributes redirectAttributes) {

        if (!bindingResult.hasErrors()) {
            try {
                pizzaService.createPizza(form);
                redirectAttributes.addFlashAttribute("adminSuccess", "Pizza bola pridaná.");
                return "redirect:/cook/pizzas";
            } catch (FormFieldException e) {
                bindingResult.rejectValue(e.getField(), "pizza.invalid", e.getMessage());
            }
        }

        fillFormPage(model);
        return "cook/pizzas/form";
    }

    @GetMapping("/{pizzaId}/edit")
    public String showEditForm(@PathVariable Long pizzaId, Model model) {
        model.addAttribute("pizzaForm", pizzaService.findForm(pizzaId));
        fillFormPage(model);
        return "cook/pizzas/form";
    }

    @PostMapping("/{pizzaId}")
    public String updatePizza(@PathVariable Long pizzaId,
                              @Valid @ModelAttribute("pizzaForm") PizzaForm form,
                              BindingResult bindingResult,
                              Model model,
                              RedirectAttributes redirectAttributes) {
        form.setId(pizzaId);

        if (!bindingResult.hasErrors()) {
            try {
                pizzaService.updatePizza(pizzaId, form);
                redirectAttributes.addFlashAttribute("adminSuccess", "Pizza bola upravená.");
                return "redirect:/cook/pizzas";
            } catch (FormFieldException e) {
                bindingResult.rejectValue(e.getField(), "pizza.invalid", e.getMessage());
            }
        }

        fillFormPage(model);
        return "cook/pizzas/form";
    }

    @PostMapping("/{pizzaId}/delete")
    public String retirePizza(@PathVariable Long pizzaId, RedirectAttributes redirectAttributes) {
        pizzaService.retirePizza(pizzaId);

        redirectAttributes.addFlashAttribute("adminSuccess", "Pizza bola vyradená z ponuky.");
        return "redirect:/cook/pizzas";
    }

    @PostMapping("/{pizzaId}/restore")
    public String restorePizza(@PathVariable Long pizzaId, RedirectAttributes redirectAttributes) {
        try {
            pizzaService.restorePizza(pizzaId);
            redirectAttributes.addFlashAttribute("adminSuccess", "Pizza bola znova zaradená do ponuky.");
        } catch (FormFieldException e) {
            redirectAttributes.addFlashAttribute("adminError", e.getMessage());
        }

        return "redirect:/cook/pizzas";
    }

    private void fillFormPage(Model model) {
        model.addAttribute("sizes", pizzaService.findSizeOptions());
        model.addAttribute("ingredients", pizzaService.findIngredientOptions());
        model.addAttribute("tags", pizzaService.findTagOptions());
    }
}