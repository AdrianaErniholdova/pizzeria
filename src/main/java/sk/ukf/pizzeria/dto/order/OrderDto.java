package sk.ukf.pizzeria.dto.order;

import sk.ukf.pizzeria.entity.CustomerOrder;
import sk.ukf.pizzeria.enums.OrderStatus;
import sk.ukf.pizzeria.entity.OrderItem;
import java.util.Comparator;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

public class OrderDto {

    private Long id;
    private OrderStatus status;
    private LocalDateTime createdAt;
    private BigDecimal totalPrice;
    private String customerName;
    private String customerEmail;
    private String customerPhone;
    private String deliveryStreet;
    private String deliveryHouseNumber;
    private String deliveryCity;
    private String deliveryZipCode;
    private String deliveryNote;
    private int totalUnits;
    private List<OrderItemDto> items;

    public OrderDto(Long id, OrderStatus status, LocalDateTime createdAt, BigDecimal totalPrice, String customerName, String customerEmail, String customerPhone, String deliveryStreet, String deliveryHouseNumber, String deliveryCity, String deliveryZipCode, String deliveryNote, int totalUnits, List<OrderItemDto> items) {
        this.id = id;
        this.status = status;
        this.createdAt = createdAt;
        this.totalPrice = totalPrice;
        this.customerName = customerName;
        this.customerEmail = customerEmail;
        this.customerPhone = customerPhone;
        this.deliveryStreet = deliveryStreet;
        this.deliveryHouseNumber = deliveryHouseNumber;
        this.deliveryCity = deliveryCity;
        this.deliveryZipCode = deliveryZipCode;
        this.deliveryNote = deliveryNote;
        this.totalUnits = totalUnits;
        this.items = items;
    }

    public static OrderDto from(CustomerOrder order) {
        int totalUnits = order.getItems().stream().mapToInt(OrderItem::getQuantity).sum();

        List<OrderItemDto> items = order.getItems().stream()
                .sorted(Comparator.comparing(OrderItem::getId))
                .map(OrderItemDto::from)
                .toList();

        return new OrderDto(
                order.getId(),
                order.getStatus(),
                order.getCreatedAt(),
                order.getTotalPrice(),
                order.getCustomerName(),
                order.getCustomerEmail(),
                order.getCustomerPhone(),
                order.getDeliveryStreet(),
                order.getDeliveryHouseNumber(),
                order.getDeliveryCity(),
                order.getDeliveryZipCode(),
                order.getDeliveryNote(),
                totalUnits,
                items);
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public OrderStatus getStatus() {
        return status;
    }

    public void setStatus(OrderStatus status) {
        this.status = status;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

    public BigDecimal getTotalPrice() {
        return totalPrice;
    }

    public void setTotalPrice(BigDecimal totalPrice) {
        this.totalPrice = totalPrice;
    }

    public String getCustomerName() {
        return customerName;
    }

    public void setCustomerName(String customerName) {
        this.customerName = customerName;
    }

    public String getCustomerEmail() {
        return customerEmail;
    }

    public void setCustomerEmail(String customerEmail) {
        this.customerEmail = customerEmail;
    }

    public String getCustomerPhone() {
        return customerPhone;
    }

    public void setCustomerPhone(String customerPhone) {
        this.customerPhone = customerPhone;
    }

    public String getDeliveryStreet() {
        return deliveryStreet;
    }

    public void setDeliveryStreet(String deliveryStreet) {
        this.deliveryStreet = deliveryStreet;
    }

    public String getDeliveryHouseNumber() {
        return deliveryHouseNumber;
    }

    public void setDeliveryHouseNumber(String deliveryHouseNumber) {
        this.deliveryHouseNumber = deliveryHouseNumber;
    }

    public String getDeliveryCity() {
        return deliveryCity;
    }

    public void setDeliveryCity(String deliveryCity) {
        this.deliveryCity = deliveryCity;
    }

    public String getDeliveryZipCode() {
        return deliveryZipCode;
    }

    public void setDeliveryZipCode(String deliveryZipCode) {
        this.deliveryZipCode = deliveryZipCode;
    }

    public String getDeliveryNote() {
        return deliveryNote;
    }

    public void setDeliveryNote(String deliveryNote) {
        this.deliveryNote = deliveryNote;
    }

    public int getTotalUnits() {
        return totalUnits;
    }

    public void setTotalUnits(int totalUnits) {
        this.totalUnits = totalUnits;
    }

    public List<OrderItemDto> getItems() {
        return items;
    }

    public void setItems(List<OrderItemDto> items) {
        this.items = items;
    }

    public boolean isCancellable() {
        return status == OrderStatus.NEW;
    }
}
