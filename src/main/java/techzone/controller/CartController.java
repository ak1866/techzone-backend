package techzone.controller;

import techzone.model.Cart;
import techzone.model.CartItem;
import techzone.repository.CartRepository;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/cart")
@CrossOrigin(origins = "*")
public class CartController {

    private final CartRepository cartRepo;

    public CartController(CartRepository cartRepo) {
        this.cartRepo = cartRepo;
    }

    @GetMapping("/{userId}")
    public Cart getCart(@PathVariable String userId) {
        return cartRepo.findByUserId(userId).orElseGet(() -> {
            Cart newCart = new Cart();
            newCart.setUserId(userId);
            return cartRepo.save(newCart);
        });
    }

    @PostMapping("/{userId}/add")
    public Cart addToCart(@PathVariable String userId, @RequestBody CartItem newItem) {
        Cart cart = getCart(userId);
        cart.getItems().stream()
                .filter(item -> item.getProduct().getId().equals(newItem.getProduct().getId()))
                .findFirst()
                .ifPresentOrElse(
                        existing -> existing.setQuantity(existing.getQuantity() + newItem.getQuantity()),
                        () -> cart.getItems().add(newItem)
                );
        return cartRepo.save(cart);
    }

    @DeleteMapping("/{userId}/remove/{productId}")
    public Cart removeItem(@PathVariable String userId, @PathVariable Long productId) {
        Cart cart = getCart(userId);
        cart.getItems().removeIf(item -> item.getProduct().getId().equals(productId));
        return cartRepo.save(cart);
    }

    @DeleteMapping("/{userId}/clear")
    public Cart clearCart(@PathVariable String userId) {
        Cart cart = getCart(userId);
        cart.getItems().clear();
        return cartRepo.save(cart);
    }
}
