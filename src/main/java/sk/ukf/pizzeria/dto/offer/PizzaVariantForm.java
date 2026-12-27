package sk.ukf.pizzeria.dto.offer;

import jakarta.validation.constraints.DecimalMax;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Digits;
import jakarta.validation.constraints.NotNull;

import java.math.BigDecimal;

public class PizzaVariantForm {

    @NotNull(message = "Veľkosť je povinná.")
    private Long sizeId;

    private boolean enabled;

    @DecimalMin(value = "0.01", message = "Cena musí byť aspoň 0,01 €.")
    @DecimalMax(value = "999.99", message = "Cena môže byť najviac 999,99 €.")
    @Digits(integer = 3, fraction = 2, message = "Cena môže mať najviac 2 desatinné miesta.")
    private BigDecimal price;

    public Long getSizeId() {
        return sizeId;
    }

    public void setSizeId(Long sizeId) {
        this.sizeId = sizeId;
    }

    public boolean isEnabled() {
        return enabled;
    }

    public void setEnabled(boolean enabled) {
        this.enabled = enabled;
    }

    public BigDecimal getPrice() {
        return price;
    }

    public void setPrice(BigDecimal price) {
        this.price = price;
    }
}
