package sk.ukf.pizzeria.dto.cart;

import sk.ukf.pizzeria.entity.CartItem;
import sk.ukf.pizzeria.entity.PizzaVariant;

import java.math.BigDecimal;

public class CartItemDto {

    private Long itemId;
    private String pizzaName;
    private String pizzaSlug;
    private String imageUrl;
    private String sizeName;
    private int diameterCm;
    private BigDecimal unitPrice;
    private int quantity;
    private BigDecimal lineTotal;
    private boolean available;

    public static CartItemDto from(CartItem item) {
        PizzaVariant variant = item.getPizzaVariant();

        CartItemDto dto = new CartItemDto();
        dto.itemId = item.getId();
        dto.pizzaName = variant.getPizza().getName();
        dto.pizzaSlug = variant.getPizza().getSlug();
        dto.imageUrl = variant.getPizza().getImageUrl();
        dto.sizeName = variant.getPizzaSize().getName();
        dto.diameterCm = variant.getPizzaSize().getDiameterCm();
        dto.unitPrice = variant.getPrice();
        dto.quantity = item.getQuantity();
        dto.lineTotal = variant.getPrice().multiply(BigDecimal.valueOf(item.getQuantity()));
        dto.available = !variant.isDeleted()
                && !variant.getPizza().isDeleted()
                && !variant.getPizzaSize().isDeleted();
        return dto;
    }

    public Long getItemId() {
        return itemId;
    }

    public String getPizzaName() {
        return pizzaName;
    }

    public String getPizzaSlug() {
        return pizzaSlug;
    }

    public String getImageUrl() {
        return imageUrl;
    }

    public String getSizeName() {
        return sizeName;
    }

    public int getDiameterCm() {
        return diameterCm;
    }

    public BigDecimal getUnitPrice() {
        return unitPrice;
    }

    public int getQuantity() {
        return quantity;
    }

    public BigDecimal getLineTotal() {
        return lineTotal;
    }

    public boolean isAvailable() {
        return available;
    }
}
