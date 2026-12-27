package sk.ukf.pizzeria.service;

import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import sk.ukf.pizzeria.dto.offer.IngredientForm;
import sk.ukf.pizzeria.dto.offer.IngredientRowDto;
import sk.ukf.pizzeria.entity.Ingredient;
import sk.ukf.pizzeria.exception.BusinessRuleException;
import sk.ukf.pizzeria.exception.FormFieldException;
import sk.ukf.pizzeria.exception.ResourceNotFoundException;
import sk.ukf.pizzeria.repository.IngredientRepository;
import sk.ukf.pizzeria.repository.PizzaRepository;

import java.util.List;

@Service
@Transactional(readOnly = true)
public class IngredientService {

    private final IngredientRepository ingredientRepository;
    private final PizzaRepository pizzaRepository;

    public IngredientService(IngredientRepository ingredientRepository, PizzaRepository pizzaRepository) {
        this.ingredientRepository = ingredientRepository;
        this.pizzaRepository = pizzaRepository;
    }

    @PreAuthorize("hasRole('COOK')")
    public List<IngredientRowDto> findActive() {
        return ingredientRepository.findByDeletedAtIsNullOrderByNameAsc().stream()
                .map(IngredientRowDto::from)
                .toList();
    }

    @PreAuthorize("hasRole('COOK')")
    public List<IngredientRowDto> findRetired() {
        return ingredientRepository.findByDeletedAtIsNotNullOrderByNameAsc().stream()
                .map(IngredientRowDto::from)
                .toList();
    }

    @PreAuthorize("hasRole('COOK')")
    public IngredientForm findForm(Long ingredientId) {
        Ingredient ingredient = findActiveIngredient(ingredientId);

        IngredientForm form = new IngredientForm();
        form.setId(ingredient.getId());
        form.setName(ingredient.getName());
        form.setDietaryType(ingredient.getDietaryType());
        form.setBaseType(ingredient.getBaseType());
        form.setDescription(ingredient.getDescription());

        return form;
    }

    @Transactional
    @PreAuthorize("hasRole('COOK')")
    public void create(IngredientForm form) {
        if (ingredientRepository.existsByNameIgnoreCase(form.getName().trim())) {
            throw new FormFieldException("name", "Ingrediencia s týmto názvom už existuje (aj vyradená).");
        }

        Ingredient ingredient = new Ingredient();
        fill(ingredient, form);
        ingredientRepository.save(ingredient);
    }

    @Transactional
    @PreAuthorize("hasRole('COOK')")
    public void update(Long ingredientId, IngredientForm form) {
        Ingredient ingredient = findActiveIngredient(ingredientId);

        if (ingredientRepository.existsByNameIgnoreCaseAndIdNot(form.getName().trim(), ingredientId)) {
            throw new FormFieldException("name", "Ingrediencia s týmto názvom už existuje (aj vyradená).");
        }

        fill(ingredient, form);
    }

    @Transactional
    @PreAuthorize("hasRole('COOK')")
    public void delete(Long ingredientId) {
        Ingredient ingredient = findActiveIngredient(ingredientId);

        if (pizzaRepository.existsActiveByIngredientId(ingredientId)) {
            throw new BusinessRuleException(
                    "Ingredienciu nie je možné vyradiť, pretože sa používa v pizzi, ktorá je v ponuke.");
        }

        ingredient.softDelete();
    }

    @Transactional
    @PreAuthorize("hasRole('COOK')")
    public void restore(Long ingredientId) {
        Ingredient ingredient = ingredientRepository.findById(ingredientId)
                .orElseThrow(() -> new ResourceNotFoundException("Ingrediencia neexistuje."));

        ingredient.restore();
    }

    private void fill(Ingredient ingredient, IngredientForm form) {
        ingredient.setName(form.getName().trim());
        ingredient.setDietaryType(form.getDietaryType());
        ingredient.setBaseType(form.getBaseType());

        String description = form.getDescription() == null ? null : form.getDescription().trim();
        ingredient.setDescription(description == null || description.isEmpty() ? null : description);
    }

    private Ingredient findActiveIngredient(Long ingredientId) {
        Ingredient ingredient = ingredientRepository.findById(ingredientId)
                .orElseThrow(() -> new ResourceNotFoundException("Ingrediencia neexistuje."));

        if (ingredient.isDeleted()) {
            throw new ResourceNotFoundException("Ingrediencia neexistuje.");
        }

        return ingredient;
    }
}
