package sk.ukf.pizzeria.dto.cart;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;

public class AddToCartForm {

    @NotNull(message = "Vyberte veľkosť pizze.")
    private Long variantId;

    @NotNull(message = "Množstvo je povinné.")
    @Min(value = 1, message = "Množstvo musí byť aspoň 1.")
    @Max(value = 20, message = "Množstvo môže byť najviac 20.")
    private Integer quantity;

    public Long getVariantId() {
        return variantId;
    }

    public void setVariantId(Long variantId) {
        this.variantId = variantId;
    }

    public Integer getQuantity() {
        return quantity;
    }

    public void setQuantity(Integer quantity) {
        this.quantity = quantity;
    }
}
