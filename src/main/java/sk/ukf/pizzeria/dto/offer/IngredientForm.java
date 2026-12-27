package sk.ukf.pizzeria.dto.offer;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import sk.ukf.pizzeria.enums.BaseType;
import sk.ukf.pizzeria.enums.DietaryType;

public class IngredientForm {

    private Long id;

    @NotBlank(message = "Názov je povinný.")
    @Size(max = 64, message = "Názov môže mať najviac 64 znakov.")
    private String name;

    @NotNull(message = "Vyberte typ ingrediencie.")
    private DietaryType dietaryType;

    private BaseType baseType;

    @Size(max = 500, message = "Popis môže mať najviac 500 znakov.")
    private String description;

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

    public DietaryType getDietaryType() {
        return dietaryType;
    }

    public void setDietaryType(DietaryType dietaryType) {
        this.dietaryType = dietaryType;
    }

    public BaseType getBaseType() {
        return baseType;
    }

    public void setBaseType(BaseType baseType) {
        this.baseType = baseType;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }
}
