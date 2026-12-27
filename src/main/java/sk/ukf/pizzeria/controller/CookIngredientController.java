package sk.ukf.pizzeria.controller;

import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
import sk.ukf.pizzeria.dto.offer.IngredientForm;
import sk.ukf.pizzeria.enums.BaseType;
import sk.ukf.pizzeria.enums.DietaryType;
import sk.ukf.pizzeria.exception.BusinessRuleException;
import sk.ukf.pizzeria.exception.FormFieldException;
import sk.ukf.pizzeria.service.IngredientService;

@Controller
@RequestMapping("/cook/ingredients")
public class CookIngredientController {

    private final IngredientService ingredientService;

    public CookIngredientController(IngredientService ingredientService) {
        this.ingredientService = ingredientService;
    }

    @GetMapping
    public String showIngredients(Model model) {
        model.addAttribute("ingredientForm", new IngredientForm());
        fillPage(model);
        return "cook/ingredients/index";
    }

    @GetMapping("/{ingredientId}/edit")
    public String showEditForm(@PathVariable Long ingredientId, Model model) {
        model.addAttribute("ingredientForm", ingredientService.findForm(ingredientId));
        fillPage(model);
        return "cook/ingredients/index";
    }

    @PostMapping
    public String createIngredient(@Valid @ModelAttribute("ingredientForm") IngredientForm form,
                                   BindingResult bindingResult,
                                   Model model,
                                   RedirectAttributes redirectAttributes) {

        if (!bindingResult.hasErrors()) {
            try {
                ingredientService.create(form);
                redirectAttributes.addFlashAttribute("adminSuccess", "Ingrediencia bola pridaná.");
                return "redirect:/cook/ingredients";
            } catch (FormFieldException e) {
                bindingResult.rejectValue(e.getField(), "ingredient.invalid", e.getMessage());
            }
        }

        fillPage(model);
        return "cook/ingredients/index";
    }

    @PostMapping("/{ingredientId}")
    public String updateIngredient(@PathVariable Long ingredientId,
                                   @Valid @ModelAttribute("ingredientForm") IngredientForm form,
                                   BindingResult bindingResult,
                                   Model model,
                                   RedirectAttributes redirectAttributes) {
        form.setId(ingredientId);

        if (!bindingResult.hasErrors()) {
            try {
                ingredientService.update(ingredientId, form);
                redirectAttributes.addFlashAttribute("adminSuccess", "Ingrediencia bola upravená.");
                return "redirect:/cook/ingredients";
            } catch (FormFieldException e) {
                bindingResult.rejectValue(e.getField(), "ingredient.invalid", e.getMessage());
            }
        }

        fillPage(model);
        return "cook/ingredients/index";
    }

    @PostMapping("/{ingredientId}/delete")
    public String deleteIngredient(@PathVariable Long ingredientId, RedirectAttributes redirectAttributes) {
        try {
            ingredientService.delete(ingredientId);
            redirectAttributes.addFlashAttribute("adminSuccess", "Ingrediencia bola vyradená.");
        } catch (BusinessRuleException e) {
            redirectAttributes.addFlashAttribute("adminError", e.getMessage());
        }

        return "redirect:/cook/ingredients";
    }

    @PostMapping("/{ingredientId}/restore")
    public String restoreIngredient(@PathVariable Long ingredientId, RedirectAttributes redirectAttributes) {
        ingredientService.restore(ingredientId);

        redirectAttributes.addFlashAttribute("adminSuccess", "Ingrediencia bola znova zaradená.");
        return "redirect:/cook/ingredients";
    }

    private void fillPage(Model model) {
        model.addAttribute("ingredients", ingredientService.findActive());
        model.addAttribute("retiredIngredients", ingredientService.findRetired());
        model.addAttribute("dietaryTypes", DietaryType.values());
        model.addAttribute("baseTypes", BaseType.values());
    }
}
