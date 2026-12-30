package techzone.repository;

import org.springframework.data.mongodb.repository.MongoRepository;
import techzone.model.Wishlist;
import java.util.Optional;

public interface WishlistRepository extends MongoRepository<Wishlist, String> {
    Optional<Wishlist> findByUserId(String userId);
}
