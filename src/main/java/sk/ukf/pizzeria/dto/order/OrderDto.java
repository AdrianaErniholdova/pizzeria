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

    public static OrderDto from(CustomerOrder order) {
        OrderDto dto = new OrderDto();
        dto.id = order.getId();
        dto.status = order.getStatus();
        dto.createdAt = order.getCreatedAt();
        dto.totalPrice = order.getTotalPrice();
        dto.customerName = order.getCustomerName();
        dto.customerEmail = order.getCustomerEmail();
        dto.customerPhone = order.getCustomerPhone();
        dto.deliveryStreet = order.getDeliveryStreet();
        dto.deliveryHouseNumber = order.getDeliveryHouseNumber();
        dto.deliveryCity = order.getDeliveryCity();
        dto.deliveryZipCode = order.getDeliveryZipCode();
        dto.deliveryNote = order.getDeliveryNote();
        dto.totalUnits = order.getItems().stream().mapToInt(OrderItem::getQuantity).sum();
        dto.items = order.getItems().stream()
                .sorted(Comparator.comparing(OrderItem::getId))
                .map(OrderItemDto::from)
                .toList();
        return dto;
    }

    public boolean isCancellable() {
        return status == OrderStatus.NEW;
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
}
