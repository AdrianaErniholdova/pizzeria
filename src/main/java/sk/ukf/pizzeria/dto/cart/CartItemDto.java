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

    public CartItemDto(Long itemId, String pizzaName, String pizzaSlug, String imageUrl, String sizeName, int diameterCm, BigDecimal unitPrice, int quantity, BigDecimal lineTotal, boolean available) {
        this.itemId = itemId;
        this.pizzaName = pizzaName;
        this.pizzaSlug = pizzaSlug;
        this.imageUrl = imageUrl;
        this.sizeName = sizeName;
        this.diameterCm = diameterCm;
        this.unitPrice = unitPrice;
        this.quantity = quantity;
        this.lineTotal = lineTotal;
        this.available = available;
    }

    public static CartItemDto from(CartItem item) {
        PizzaVariant variant = item.getPizzaVariant();

        boolean available = !variant.isDeleted()
                && !variant.getPizza().isDeleted()
                && !variant.getPizzaSize().isDeleted();

        return new CartItemDto(
                item.getId(),
                variant.getPizza().getName(),
                variant.getPizza().getSlug(),
                variant.getPizza().getImageUrl(),
                variant.getPizzaSize().getName(),
                variant.getPizzaSize().getDiameterCm(),
                variant.getPrice(),
                item.getQuantity(),
                variant.getPrice().multiply(BigDecimal.valueOf(item.getQuantity())),
                available);
    }

    public Long getItemId() {
        return itemId;
    }

    public void setItemId(Long itemId) {
        this.itemId = itemId;
    }

    public String getPizzaName() {
        return pizzaName;
    }

    public void setPizzaName(String pizzaName) {
        this.pizzaName = pizzaName;
    }

    public String getPizzaSlug() {
        return pizzaSlug;
    }

    public void setPizzaSlug(String pizzaSlug) {
        this.pizzaSlug = pizzaSlug;
    }

    public String getImageUrl() {
        return imageUrl;
    }

    public void setImageUrl(String imageUrl) {
        this.imageUrl = imageUrl;
    }

    public String getSizeName() {
        return sizeName;
    }

    public void setSizeName(String sizeName) {
        this.sizeName = sizeName;
    }

    public int getDiameterCm() {
        return diameterCm;
    }

    public void setDiameterCm(int diameterCm) {
        this.diameterCm = diameterCm;
    }

    public BigDecimal getUnitPrice() {
        return unitPrice;
    }

    public void setUnitPrice(BigDecimal unitPrice) {
        this.unitPrice = unitPrice;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public BigDecimal getLineTotal() {
        return lineTotal;
    }

    public void setLineTotal(BigDecimal lineTotal) {
        this.lineTotal = lineTotal;
    }

    public boolean isAvailable() {
        return available;
    }

    public void setAvailable(boolean available) {
        this.available = available;
    }
}
