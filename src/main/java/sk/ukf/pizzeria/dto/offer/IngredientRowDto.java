package sk.ukf.pizzeria.dto.offer;

import sk.ukf.pizzeria.entity.Ingredient;

public class IngredientRowDto {

    private Long id;
    private String name;
    private String dietaryLabel;
    private String baseLabel;
    private String description;
    private boolean deleted;

    public IngredientRowDto(Long id, String name, String dietaryLabel, String baseLabel,
                            String description, boolean deleted) {
        this.id = id;
        this.name = name;
        this.dietaryLabel = dietaryLabel;
        this.baseLabel = baseLabel;
        this.description = description;
        this.deleted = deleted;
    }

    public static IngredientRowDto from(Ingredient ingredient) {
        String baseLabel = ingredient.getBaseType() != null ? ingredient.getBaseType().getLabel() : null;

        return new IngredientRowDto(
                ingredient.getId(),
                ingredient.getName(),
                ingredient.getDietaryType().getLabel(),
                baseLabel,
                ingredient.getDescription(),
                ingredient.isDeleted());
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDietaryLabel() {
        return dietaryLabel;
    }

    public void setDietaryLabel(String dietaryLabel) {
        this.dietaryLabel = dietaryLabel;
    }

    public String getBaseLabel() {
        return baseLabel;
    }

    public void setBaseLabel(String baseLabel) {
        this.baseLabel = baseLabel;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public boolean isDeleted() {
        return deleted;
    }

    public void setDeleted(boolean deleted) {
        this.deleted = deleted;
    }
}
