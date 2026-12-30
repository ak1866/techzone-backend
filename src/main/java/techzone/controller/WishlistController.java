package techzone.controller;

import org.springframework.web.bind.annotation.*;
import techzone.model.Product;
import techzone.model.Wishlist;
import techzone.repository.WishlistRepository;

@RestController
@RequestMapping("/api/wishlist")
@CrossOrigin(origins = "*")

public class WishlistController {

    private final WishlistRepository wishlistRepo;

    public WishlistController(WishlistRepository wishlistRepo) {
        this.wishlistRepo = wishlistRepo;
    }

    @GetMapping("/{userId}")
    public Wishlist getWishlist(@PathVariable String userId) {
        return wishlistRepo.findByUserId(userId).orElseGet(() -> {
            Wishlist w = new Wishlist();
            w.setUserId(userId);
            return wishlistRepo.save(w);
        });
    }

    @PostMapping("/{userId}/add")
    public Wishlist addToWishlist(@PathVariable String userId, @RequestBody Product product) {
        Wishlist wishlist = getWishlist(userId);
        boolean exists = wishlist.getProducts().stream()
                .anyMatch(p -> p.getId().equals(product.getId()));

        if (!exists) {
            wishlist.getProducts().add(product);
        }
        return wishlistRepo.save(wishlist);
    }

    @DeleteMapping("/{userId}/remove/{productId}")
    public Wishlist removeFromWishlist(@PathVariable String userId, @PathVariable Long productId) {
        Wishlist wishlist = getWishlist(userId);
        wishlist.getProducts().removeIf(p -> p.getId().equals(productId));
        return wishlistRepo.save(wishlist);
    }
}
