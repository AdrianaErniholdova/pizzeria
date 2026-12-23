package sk.ukf.pizzeria.service;

import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import sk.ukf.pizzeria.dto.order.CheckoutForm;
import sk.ukf.pizzeria.dto.order.OrderDto;
import sk.ukf.pizzeria.entity.*;
import sk.ukf.pizzeria.enums.OrderStatus;
import sk.ukf.pizzeria.exception.BusinessRuleException;
import sk.ukf.pizzeria.exception.ResourceNotFoundException;
import sk.ukf.pizzeria.repository.AddressRepository;
import sk.ukf.pizzeria.repository.CartRepository;
import sk.ukf.pizzeria.repository.CustomerOrderRepository;
import sk.ukf.pizzeria.repository.UserRepository;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Service
@Transactional(readOnly = true)
public class OrderService {

    private final CustomerOrderRepository orderRepository;
    private final CartRepository cartRepository;
    private final AddressRepository addressRepository;
    private final UserRepository userRepository;

    public OrderService(CustomerOrderRepository orderRepository,
                        CartRepository cartRepository,
                        AddressRepository addressRepository,
                        UserRepository userRepository) {
        this.orderRepository = orderRepository;
        this.cartRepository = cartRepository;
        this.addressRepository = addressRepository;
        this.userRepository = userRepository;
    }

    @PreAuthorize("hasRole('CUSTOMER') and @userPermission.checkSelf(#userId, authentication)")
    public List<OrderDto> findOrders(Long userId) {
        return orderRepository.findByCustomerIdOrderByCreatedAtDesc(userId).stream()
                .map(OrderDto::from)
                .toList();
    }

    @PreAuthorize("hasRole('CUSTOMER') and @orderPermission.checkOwner(#orderId, authentication)")
    public OrderDto findOrder(Long orderId) {
        CustomerOrder order = orderRepository.findDetailById(orderId)
                .orElseThrow(() -> new ResourceNotFoundException("Objednávka neexistuje."));

        return OrderDto.from(order);
    }

    @Transactional
    @PreAuthorize("hasRole('CUSTOMER') and @userPermission.checkSelf(#userId, authentication) "
            + "and @addressPermission.checkOwner(#form.addressId, authentication)")
    public Long createOrder(Long userId, CheckoutForm form) {
        User user = userRepository.findByIdAndDeletedAtIsNull(userId)
                .orElseThrow(() -> new ResourceNotFoundException("Používateľ s ID " + userId + " neexistuje"));

        Cart cart = cartRepository.findByUserId(userId)
                .filter(c -> !c.getItems().isEmpty())
                .orElseThrow(() -> new BusinessRuleException("Košík je prázdny."));

        Address address = addressRepository.findByIdAndDeletedAtIsNull(form.getAddressId())
                .orElseThrow(() -> new ResourceNotFoundException("Adresa neexistuje."));

        CustomerOrder order = new CustomerOrder();
        order.setCustomer(user);
        order.setStatus(OrderStatus.NEW);
        order.setCustomerName(user.getFullName());
        order.setCustomerEmail(user.getEmail());
        order.setCustomerPhone(user.getPhone());
        order.setDeliveryStreet(address.getStreet());
        order.setDeliveryHouseNumber(address.getHouseNumber());
        order.setDeliveryCity(address.getCity());
        order.setDeliveryZipCode(address.getZipCode());
        order.setDeliveryNote(normalizeNote(form.getNote()));

        BigDecimal total = BigDecimal.ZERO;

        for (CartItem cartItem : cart.getItems()) {
            PizzaVariant variant = cartItem.getPizzaVariant();

            if (variant.isDeleted() || variant.getPizza().isDeleted() || variant.getPizzaSize().isDeleted()) {
                throw new BusinessRuleException(
                        "Košík obsahuje položku, ktorá už nie je v ponuke. Odstráňte ju a skúste to znova.");
            }

            BigDecimal lineTotal = variant.getPrice().multiply(BigDecimal.valueOf(cartItem.getQuantity()));

            OrderItem orderItem = new OrderItem();
            orderItem.setOrder(order);
            orderItem.setPizzaVariant(variant);
            orderItem.setQuantity(cartItem.getQuantity());
            orderItem.setPizzaName(variant.getPizza().getName());
            orderItem.setSizeName(variant.getPizzaSize().getName());
            orderItem.setUnitPrice(variant.getPrice());
            orderItem.setLineTotal(lineTotal);

            order.getItems().add(orderItem);
            total = total.add(lineTotal);
        }

        order.setTotalPrice(total);

        CustomerOrder saved = orderRepository.save(order);
        cart.getItems().clear();

        return saved.getId();
    }

    @Transactional
    @PreAuthorize("hasRole('CUSTOMER') and @orderPermission.checkOwner(#orderId, authentication)")
    public void cancelOrder(Long orderId) {
        int changed = orderRepository.changeStatus(orderId, OrderStatus.NEW, OrderStatus.CANCELLED, LocalDateTime.now());

        if (changed == 0) {
            throw new BusinessRuleException("Objednávku už nie je možné zrušiť, pretože sa spracúva.");
        }
    }

    private String normalizeNote(String note) {
        if (note == null) {
            return null;
        }
        String trimmed = note.trim();
        return trimmed.isEmpty() ? null : trimmed;
    }
}
