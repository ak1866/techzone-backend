package techzone.service;

import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.cache.annotation.Caching;
import org.springframework.stereotype.Service;
import techzone.model.Product;
import techzone.repository.ProductRepository;

import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class ProductService {

    private final ProductRepository productRepository;

    public ProductService(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    @Cacheable(value = "products", key = "{#category, #search, #sortBy}")
    public List<Product> getProducts(String category, String search, String sortBy) {
        List<Product> products = productRepository.findAll();

        if (category != null && !category.isBlank() && !category.equalsIgnoreCase("All")) {
            products = products.stream()
                    .filter(p -> p.getCategory() != null && p.getCategory().equalsIgnoreCase(category))
                    .collect(Collectors.toList());
        }

        if (search != null && !search.isBlank()) {
            String query = search.toLowerCase();
            products = products.stream()
                    .filter(p -> (p.getName() != null && p.getName().toLowerCase().contains(query)) ||
                            (p.getBrand() != null && p.getBrand().toLowerCase().contains(query)))
                    .collect(Collectors.toList());
        }

        if (sortBy != null) {
            switch (sortBy.toLowerCase()) {
                case "price_asc":
                    products.sort(Comparator.comparingDouble(Product::getPrice));
                    break;
                case "price_desc":
                    products.sort(Comparator.comparingDouble(Product::getPrice).reversed());
                    break;
                case "name_asc":
                    products.sort(Comparator.comparing(Product::getName, String.CASE_INSENSITIVE_ORDER));
                    break;
                case "rating_desc":
                    products.sort(Comparator.comparingDouble(Product::getRating).reversed());
                    break;
            }
        }

        return products;
    }

    @Cacheable(value = "productById", key = "#id")
    public Product getProductById(Long id) {
        return productRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Product not found with id: " + id));
    }

    @Caching(evict = {
            @CacheEvict(value = "products", allEntries = true),
            @CacheEvict(value = "productById", allEntries = true)
    })
    public Product addProduct(Product product) {
        if (product.getId() == null) {
            long nextId = productRepository.findAll().stream()
                    .mapToLong(p -> p.getId() != null ? p.getId() : 0L)
                    .max()
                    .orElse(0L) + 1;
            product.setId(nextId);
        }
        return productRepository.save(product);
    }

    @Caching(evict = {
            @CacheEvict(value = "products", allEntries = true),
            @CacheEvict(value = "productById", key = "#id")
    })
    public void deleteProduct(Long id) {
        productRepository.deleteById(id);
    }
}
