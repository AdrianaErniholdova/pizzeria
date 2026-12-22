package sk.ukf.pizzeria.service;

import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import sk.ukf.pizzeria.dto.cart.AddToCartForm;
import sk.ukf.pizzeria.dto.cart.CartDto;
import sk.ukf.pizzeria.dto.cart.UpdateQuantityForm;
import sk.ukf.pizzeria.entity.Cart;
import sk.ukf.pizzeria.entity.CartItem;
import sk.ukf.pizzeria.entity.PizzaVariant;
import sk.ukf.pizzeria.entity.User;
import sk.ukf.pizzeria.exception.ResourceNotFoundException;
import sk.ukf.pizzeria.repository.CartItemRepository;
import sk.ukf.pizzeria.repository.CartRepository;
import sk.ukf.pizzeria.repository.PizzaVariantRepository;
import sk.ukf.pizzeria.repository.UserRepository;

@Service
@Transactional(readOnly = true)
public class CartService {

    private static final int MAX_QUANTITY = 20;

    private final CartRepository cartRepository;
    private final CartItemRepository cartItemRepository;
    private final PizzaVariantRepository pizzaVariantRepository;
    private final UserRepository userRepository;

    public CartService(CartRepository cartRepository,
                       CartItemRepository cartItemRepository,
                       PizzaVariantRepository pizzaVariantRepository,
                       UserRepository userRepository) {
        this.cartRepository = cartRepository;
        this.cartItemRepository = cartItemRepository;
        this.pizzaVariantRepository = pizzaVariantRepository;
        this.userRepository = userRepository;
    }

    @PreAuthorize("hasRole('CUSTOMER') and @userPermission.checkSelf(#userId, authentication)")
    public CartDto getCart(Long userId) {
        return cartRepository.findByUserId(userId)
                .map(CartDto::from)
                .orElseGet(CartDto::empty);
    }

    @PreAuthorize("hasRole('CUSTOMER') and @userPermission.checkSelf(#userId, authentication)")
    public long countUnits(Long userId) {
        return cartItemRepository.countUnitsByUserId(userId);
    }

    @Transactional
    @PreAuthorize("hasRole('CUSTOMER') and @userPermission.checkSelf(#userId, authentication)")
    public void addItem(Long userId, AddToCartForm form) {
        PizzaVariant variant = pizzaVariantRepository.findAvailableById(form.getVariantId())
                .orElseThrow(() -> new ResourceNotFoundException("Zvolená veľkosť pizze nie je dostupná."));

        Cart cart = cartRepository.findByUserId(userId)
                .orElseGet(() -> createCart(userId));

        CartItem existing = cart.getItems().stream()
                .filter(item -> item.getPizzaVariant().getId().equals(variant.getId()))
                .findFirst()
                .orElse(null);

        if (existing != null) {
            existing.setQuantity(Math.min(MAX_QUANTITY, existing.getQuantity() + form.getQuantity()));
            return;
        }

        CartItem item = new CartItem();
        item.setPizzaVariant(variant);
        item.setQuantity(form.getQuantity());
        cart.addItem(item);
    }

    @Transactional
    @PreAuthorize("hasRole('CUSTOMER') and @cartPermission.checkOwner(#itemId, authentication)")
    public void updateQuantity(Long itemId, UpdateQuantityForm form) {
        CartItem item = findItem(itemId);
        item.setQuantity(form.getQuantity());
    }

    @Transactional
    @PreAuthorize("hasRole('CUSTOMER') and @cartPermission.checkOwner(#itemId, authentication)")
    public void removeItem(Long itemId) {
        CartItem item = findItem(itemId);
        item.getCart().removeItem(item);
    }

    private Cart createCart(Long userId) {
        User user = userRepository.findByIdAndDeletedAtIsNull(userId)
                .orElseThrow(() -> new ResourceNotFoundException("Používateľ s ID " + userId + " neexistuje"));

        Cart cart = new Cart();
        cart.setUser(user);
        return cartRepository.save(cart);
    }

    private CartItem findItem(Long itemId) {
        return cartItemRepository.findById(itemId)
                .orElseThrow(() -> new ResourceNotFoundException("Položka košíka neexistuje."));
    }
}
