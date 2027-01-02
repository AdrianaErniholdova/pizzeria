package sk.ukf.pizzeria.service;

import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import sk.ukf.pizzeria.dto.offer.IngredientRowDto;
import sk.ukf.pizzeria.dto.offer.PizzaForm;
import sk.ukf.pizzeria.dto.offer.PizzaRowDto;
import sk.ukf.pizzeria.dto.offer.PizzaVariantForm;
import sk.ukf.pizzeria.dto.offer.SizeOptionDto;
import sk.ukf.pizzeria.dto.offer.TagRowDto;
import sk.ukf.pizzeria.entity.Ingredient;
import sk.ukf.pizzeria.entity.Pizza;
import sk.ukf.pizzeria.entity.PizzaSize;
import sk.ukf.pizzeria.entity.PizzaVariant;
import sk.ukf.pizzeria.entity.Tag;
import sk.ukf.pizzeria.exception.FormFieldException;
import sk.ukf.pizzeria.exception.ResourceNotFoundException;
import sk.ukf.pizzeria.repository.IngredientRepository;
import sk.ukf.pizzeria.repository.PizzaRepository;
import sk.ukf.pizzeria.repository.PizzaSizeRepository;
import sk.ukf.pizzeria.repository.TagRepository;
import sk.ukf.pizzeria.util.SlugUtil;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

@Service
@Transactional(readOnly = true)
public class PizzaManagementService {

    private final PizzaRepository pizzaRepository;
    private final PizzaSizeRepository sizeRepository;
    private final IngredientRepository ingredientRepository;
    private final TagRepository tagRepository;

    public PizzaManagementService(PizzaRepository pizzaRepository,
                                  PizzaSizeRepository sizeRepository,
                                  IngredientRepository ingredientRepository,
                                  TagRepository tagRepository) {
        this.pizzaRepository = pizzaRepository;
        this.sizeRepository = sizeRepository;
        this.ingredientRepository = ingredientRepository;
        this.tagRepository = tagRepository;
    }

    @PreAuthorize("hasRole('COOK')")
    public List<PizzaRowDto> findActivePizzas() {
        return pizzaRepository.findByDeletedAtIsNullOrderByNameAsc().stream()
                .map(PizzaRowDto::from)
                .toList();
    }

    @PreAuthorize("hasRole('COOK')")
    public List<PizzaRowDto> findRetiredPizzas() {
        return pizzaRepository.findByDeletedAtIsNotNullOrderByNameAsc().stream()
                .map(PizzaRowDto::from)
                .toList();
    }

    @PreAuthorize("hasRole('COOK')")
    public List<SizeOptionDto> findSizeOptions() {
        return sizeRepository.findByDeletedAtIsNullOrderByDiameterCmAsc().stream()
                .map(SizeOptionDto::from)
                .toList();
    }

    @PreAuthorize("hasRole('COOK')")
    public List<IngredientRowDto> findIngredientOptions() {
        return ingredientRepository.findByDeletedAtIsNullOrderByNameAsc().stream()
                .map(IngredientRowDto::from)
                .toList();
    }

    @PreAuthorize("hasRole('COOK')")
    public List<TagRowDto> findTagOptions() {
        return tagRepository.findByDeletedAtIsNullOrderByNameAsc().stream()
                .map(TagRowDto::from)
                .toList();
    }

    @PreAuthorize("hasRole('COOK')")
    public PizzaForm newForm() {
        PizzaForm form = new PizzaForm();

        for (PizzaSize size : sizeRepository.findByDeletedAtIsNullOrderByDiameterCmAsc()) {
            PizzaVariantForm variantForm = new PizzaVariantForm();
            variantForm.setSizeId(size.getId());
            form.getVariants().add(variantForm);
        }

        return form;
    }

    @PreAuthorize("hasRole('COOK')")
    public PizzaForm findForm(Long pizzaId) {
        Pizza pizza = findActivePizza(pizzaId);

        PizzaForm form = new PizzaForm();
        form.setId(pizza.getId());
        form.setName(pizza.getName());
        form.setDescription(pizza.getDescription());
        form.setImageUrl(pizza.getImageUrl());
        pizza.getIngredients().stream()
                .filter(ingredient -> !ingredient.isDeleted())
                .forEach(ingredient -> form.getIngredientIds().add(ingredient.getId()));
        pizza.getTags().stream()
                .filter(tag -> !tag.isDeleted())
                .forEach(tag -> form.getTagIds().add(tag.getId()));

        Map<Long, PizzaVariant> activeBySize = new HashMap<>();
        for (PizzaVariant variant : pizza.getVariants()) {
            if (!variant.isDeleted()) {
                activeBySize.put(variant.getPizzaSize().getId(), variant);
            }
        }

        for (PizzaSize size : sizeRepository.findByDeletedAtIsNullOrderByDiameterCmAsc()) {
            PizzaVariantForm variantForm = new PizzaVariantForm();
            variantForm.setSizeId(size.getId());

            PizzaVariant variant = activeBySize.get(size.getId());
            if (variant != null) {
                variantForm.setEnabled(true);
                variantForm.setPrice(variant.getPrice());
            }

            form.getVariants().add(variantForm);
        }

        return form;
    }

    @Transactional
    @PreAuthorize("hasRole('COOK')")
    public Long createPizza(PizzaForm form) {
        if (pizzaRepository.existsByNameIgnoreCaseAndDeletedAtIsNull(form.getName().trim())) {
            throw new FormFieldException("name", "Pizza s týmto názvom už existuje.");
        }

        Pizza pizza = new Pizza();
        pizza.setSlug(SlugUtil.uniqueSlug(form.getName(), pizzaRepository::existsBySlug));
        applyForm(pizza, form);

        return pizzaRepository.save(pizza).getId();
    }

    @Transactional
    @PreAuthorize("hasRole('COOK')")
    public void updatePizza(Long pizzaId, PizzaForm form) {
        Pizza pizza = findActivePizza(pizzaId);

        if (pizzaRepository.existsByNameIgnoreCaseAndDeletedAtIsNullAndIdNot(form.getName().trim(), pizzaId)) {
            throw new FormFieldException("name", "Pizza s týmto názvom už existuje.");
        }

        applyForm(pizza, form);
    }

    @Transactional
    @PreAuthorize("hasRole('COOK')")
    public void retirePizza(Long pizzaId) {
        findActivePizza(pizzaId).softDelete();
    }

    @Transactional
    @PreAuthorize("hasRole('COOK')")
    public void restorePizza(Long pizzaId) {
        Pizza pizza = pizzaRepository.findDetailById(pizzaId)
                .orElseThrow(() -> new ResourceNotFoundException("Pizza neexistuje."));

        if (pizzaRepository.existsByNameIgnoreCaseAndDeletedAtIsNullAndIdNot(pizza.getName(), pizzaId)) {
            throw new FormFieldException("name", "Pizza s týmto názvom už je v ponuke.");
        }

        List<String> retiredIngredients = pizza.getIngredients().stream()
                .filter(Ingredient::isDeleted)
                .map(Ingredient::getName)
                .sorted()
                .toList();

        if (!retiredIngredients.isEmpty()) {
            throw new FormFieldException("ingredientIds",
                    "Pizzu nejde obnoviť, obsahuje vyradené ingrediencie: " + String.join(", ", retiredIngredients)
                            + ". Najprv ich obnovte.");
        }

        pizza.restore();
    }

    private void applyForm(Pizza pizza, PizzaForm form) {
        Set<Ingredient> ingredients = loadIngredients(form);
        Set<Tag> tags = loadTags(form);
        Map<Long, PizzaSize> sizes = loadSizes();

        validateVariants(form, sizes);

        pizza.setName(form.getName().trim());
        pizza.setDescription(blankToNull(form.getDescription()));
        pizza.setImageUrl(blankToNull(form.getImageUrl()));
        pizza.setIngredients(ingredients);
        pizza.setTags(tags);

        Map<Long, PizzaVariant> existing = new HashMap<>();
        for (PizzaVariant variant : pizza.getVariants()) {
            existing.put(variant.getPizzaSize().getId(), variant);
        }

        for (PizzaVariantForm variantForm : form.getVariants()) {
            PizzaVariant variant = existing.get(variantForm.getSizeId());

            if (variantForm.isEnabled()) {
                BigDecimal price = variantForm.getPrice().setScale(2, RoundingMode.HALF_UP);

                if (variant == null) {
                    variant = new PizzaVariant();
                    variant.setPizzaSize(sizes.get(variantForm.getSizeId()));
                    variant.setPrice(price);
                    pizza.addVariant(variant);
                } else {
                    variant.setPrice(price);
                    variant.restore();
                }
            } else if (variant != null && !variant.isDeleted()) {
                variant.softDelete();
            }
        }
    }

    private Set<Ingredient> loadIngredients(PizzaForm form) {
        Set<Long> ids = new LinkedHashSet<>(form.getIngredientIds());
        List<Ingredient> ingredients = ingredientRepository.findByIdInAndDeletedAtIsNull(ids);

        if (ingredients.size() != ids.size()) {
            throw new FormFieldException("ingredientIds", "Zvolená ingrediencia neexistuje.");
        }

        long bases = ingredients.stream().filter(ingredient -> ingredient.getBaseType() != null).count();
        if (bases != 1) {
            throw new FormFieldException("ingredientIds",
                    "Pizza musí mať práve jeden základ (paradajkový alebo smotanový).");
        }

        if (ingredients.size() < 2) {
            throw new FormFieldException("ingredientIds", "Vyberte aspoň jednu ingredienciu okrem základu.");
        }

        return new HashSet<>(ingredients);
    }

    private Set<Tag> loadTags(PizzaForm form) {
        Set<Long> ids = new LinkedHashSet<>(form.getTagIds());
        List<Tag> tags = tagRepository.findByIdInAndDeletedAtIsNull(ids);

        if (tags.size() != ids.size()) {
            throw new FormFieldException("tagIds", "Zvolený tag neexistuje.");
        }

        return new HashSet<>(tags);
    }

    private Map<Long, PizzaSize> loadSizes() {
        Map<Long, PizzaSize> sizes = new HashMap<>();
        for (PizzaSize size : sizeRepository.findByDeletedAtIsNullOrderByDiameterCmAsc()) {
            sizes.put(size.getId(), size);
        }
        return sizes;
    }

    private void validateVariants(PizzaForm form, Map<Long, PizzaSize> sizes) {
        Set<Long> seen = new HashSet<>();
        boolean anyEnabled = false;

        for (PizzaVariantForm variantForm : form.getVariants()) {
            if (!sizes.containsKey(variantForm.getSizeId()) || !seen.add(variantForm.getSizeId())) {
                throw new FormFieldException("variants", "Neplatná veľkosť pizze.");
            }

            if (variantForm.isEnabled()) {
                anyEnabled = true;

                if (variantForm.getPrice() == null) {
                    throw new FormFieldException("variants", "Pri každej zvolenej veľkosti zadajte cenu.");
                }
            }
        }

        if (!anyEnabled) {
            throw new FormFieldException("variants", "Pizza musí mať aspoň jednu veľkosť s cenou.");
        }
    }

    private Pizza findActivePizza(Long pizzaId) {
        Pizza pizza = pizzaRepository.findDetailById(pizzaId)
                .orElseThrow(() -> new ResourceNotFoundException("Pizza neexistuje."));

        if (pizza.isDeleted()) {
            throw new ResourceNotFoundException("Pizza neexistuje.");
        }

        return pizza;
    }

    private String blankToNull(String value) {
        if (value == null) {
            return null;
        }
        String trimmed = value.trim();
        return trimmed.isEmpty() ? null : trimmed;
    }
}