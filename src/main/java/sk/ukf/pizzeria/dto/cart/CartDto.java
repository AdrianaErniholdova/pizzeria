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

    public static CartDto from(Cart cart) {
        List<CartItemDto> items = cart.getItems().stream()
                .map(CartItemDto::from)
                .sorted(Comparator.comparing(CartItemDto::getItemId))
                .toList();

        CartDto dto = new CartDto();
        dto.items = items;
        dto.total = items.stream()
                .filter(CartItemDto::isAvailable)
                .map(CartItemDto::getLineTotal)
                .reduce(BigDecimal.ZERO, BigDecimal::add);
        dto.totalUnits = items.stream()
                .filter(CartItemDto::isAvailable)
                .mapToInt(CartItemDto::getQuantity)
                .sum();
        dto.hasUnavailableItems = items.stream().anyMatch(item -> !item.isAvailable());
        return dto;
    }

    public static CartDto empty() {
        CartDto dto = new CartDto();
        dto.items = List.of();
        dto.total = BigDecimal.ZERO;
        dto.totalUnits = 0;
        dto.hasUnavailableItems = false;
        return dto;
    }

    public List<CartItemDto> getItems() {
        return items;
    }

    public BigDecimal getTotal() {
        return total;
    }

    public int getTotalUnits() {
        return totalUnits;
    }

    public boolean isHasUnavailableItems() {
        return hasUnavailableItems;
    }

    public boolean isEmpty() {
        return items.isEmpty();
    }
}
