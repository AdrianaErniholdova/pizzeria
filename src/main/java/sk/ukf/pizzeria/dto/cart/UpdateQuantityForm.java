package sk.ukf.pizzeria.dto.cart;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;

public class UpdateQuantityForm {

    @NotNull(message = "Množstvo je povinné.")
    @Min(value = 1, message = "Množstvo musí byť aspoň 1.")
    @Max(value = 20, message = "Množstvo môže byť najviac 20.")
    private Integer quantity;

    public Integer getQuantity() {
        return quantity;
    }

    public void setQuantity(Integer quantity) {
        this.quantity = quantity;
    }
}
