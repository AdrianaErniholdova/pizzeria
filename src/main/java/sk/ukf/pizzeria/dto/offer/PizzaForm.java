package sk.ukf.pizzeria.dto.offer;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

import java.util.ArrayList;
import java.util.List;

public class PizzaForm {

    private Long id;

    @NotBlank(message = "Názov je povinný.")
    @Size(max = 64, message = "Názov môže mať najviac 64 znakov.")
    private String name;

    @Size(max = 2000, message = "Popis môže mať najviac 2000 znakov.")
    private String description;

    @Size(max = 255, message = "Adresa obrázka môže mať najviac 255 znakov.")
    @Pattern(regexp = "^(https?://\\S+|/\\S+)?$",
            message = "Zadajte adresu obrázka v tvare https://... alebo /images/...")
    private String imageUrl;

    private List<Long> ingredientIds = new ArrayList<>();

    private List<Long> tagIds = new ArrayList<>();

    @Valid
    private List<PizzaVariantForm> variants = new ArrayList<>();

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

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getImageUrl() {
        return imageUrl;
    }

    public void setImageUrl(String imageUrl) {
        this.imageUrl = imageUrl;
    }

    public List<Long> getIngredientIds() {
        return ingredientIds;
    }

    public void setIngredientIds(List<Long> ingredientIds) {
        this.ingredientIds = ingredientIds;
    }

    public List<Long> getTagIds() {
        return tagIds;
    }

    public void setTagIds(List<Long> tagIds) {
        this.tagIds = tagIds;
    }

    public List<PizzaVariantForm> getVariants() {
        return variants;
    }

    public void setVariants(List<PizzaVariantForm> variants) {
        this.variants = variants;
    }
}
