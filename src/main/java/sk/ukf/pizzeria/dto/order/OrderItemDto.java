package sk.ukf.pizzeria.dto.order;

import sk.ukf.pizzeria.entity.OrderItem;

import java.math.BigDecimal;

public class OrderItemDto {

    private String pizzaName;
    private String sizeName;
    private BigDecimal unitPrice;
    private int quantity;
    private BigDecimal lineTotal;

    public OrderItemDto(String pizzaName, String sizeName, BigDecimal unitPrice, int quantity, BigDecimal lineTotal) {
        this.pizzaName = pizzaName;
        this.sizeName = sizeName;
        this.unitPrice = unitPrice;
        this.quantity = quantity;
        this.lineTotal = lineTotal;
    }

    public static OrderItemDto from(OrderItem item) {
        return new OrderItemDto(
                item.getPizzaName(),
                item.getSizeName(),
                item.getUnitPrice(),
                item.getQuantity(),
                item.getLineTotal());
    }

    public String getPizzaName() {
        return pizzaName;
    }

    public void setPizzaName(String pizzaName) {
        this.pizzaName = pizzaName;
    }

    public String getSizeName() {
        return sizeName;
    }

    public void setSizeName(String sizeName) {
        this.sizeName = sizeName;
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
}
