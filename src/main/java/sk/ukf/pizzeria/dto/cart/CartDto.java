package sk.ukf.pizzeria.dto.cart;

import sk.ukf.pizzeria.entity.Cart;

import java.math.BigDecimal;
import java.util.Comparator;
import java.util.List;

public class CartDto {

    private List<CartItemDto> items;
    private BigDecimal total;
    private int totalUnits;
    private boolean hasUnavailableItems;

    public CartDto(List<CartItemDto> items, BigDecimal total, int totalUnits, boolean hasUnavailableItems) {
        this.items = items;
        this.total = total;
        this.totalUnits = totalUnits;
        this.hasUnavailableItems = hasUnavailableItems;
    }

    public static CartDto from(Cart cart) {
        List<CartItemDto> items = cart.getItems().stream()
                .map(CartItemDto::from)
                .sorted(Comparator.comparing(CartItemDto::getItemId))
                .toList();

        BigDecimal total = items.stream()
                .filter(CartItemDto::isAvailable)
                .map(CartItemDto::getLineTotal)
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        int totalUnits = items.stream()
                .filter(CartItemDto::isAvailable)
                .mapToInt(CartItemDto::getQuantity)
                .sum();

        boolean hasUnavailableItems = items.stream().anyMatch(item -> !item.isAvailable());

        return new CartDto(items, total, totalUnits, hasUnavailableItems);
    }

    public static CartDto empty() {
        return new CartDto(List.of(), BigDecimal.ZERO, 0, false);
    }

    public List<CartItemDto> getItems() {
        return items;
    }

    public void setItems(List<CartItemDto> items) {
        this.items = items;
    }

    public BigDecimal getTotal() {
        return total;
    }

    public void setTotal(BigDecimal total) {
        this.total = total;
    }

    public int getTotalUnits() {
        return totalUnits;
    }

    public void setTotalUnits(int totalUnits) {
        this.totalUnits = totalUnits;
    }

    public boolean isHasUnavailableItems() {
        return hasUnavailableItems;
    }

    public void setHasUnavailableItems(boolean hasUnavailableItems) {
        this.hasUnavailableItems = hasUnavailableItems;
    }

    public boolean isEmpty() {
        return items.isEmpty();
    }
}
