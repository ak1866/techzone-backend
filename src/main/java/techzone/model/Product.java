package techzone.model;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import java.util.List;

@Document(collection = "products")
public class Product {

    @Id
    private Long id;
    private String name;
    private String brand;
    private String category;
    private double price;
    private double originalPrice;
    private double rating;
    private int reviews;
    private String image;
    private String description;
    private List<String> features;
    private List<Specification> specifications;

    public Product() {}

    public Product(Long id, String name, String brand, String category, double price, double originalPrice,
                   double rating, int reviews, String image, String description,
                   List<String> features, List<Specification> specifications) {
        this.id = id;
        this.name = name;
        this.brand = brand;
        this.category = category;
        this.price = price;
        this.originalPrice = originalPrice;
        this.rating = rating;
        this.reviews = reviews;
        this.image = image;
        this.description = description;
        this.features = features;
        this.specifications = specifications;
    }

    public static class Specification {
        private String key;
        private String value;

        public Specification() {}

        public Specification(String key, String value) {
            this.key = key;
            this.value = value;
        }

        public String getKey() { return key; }
        public void setKey(String key) { this.key = key; }

        public String getValue() { return value; }
        public void setValue(String value) { this.value = value; }
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getBrand() { return brand; }
    public void setBrand(String brand) { this.brand = brand; }

    public String getCategory() { return category; }
    public void setCategory(String category) { this.category = category; }

    public double getPrice() { return price; }
    public void setPrice(double price) { this.price = price; }

    public double getOriginalPrice() { return originalPrice; }
    public void setOriginalPrice(double originalPrice) { this.originalPrice = originalPrice; }

    public double getRating() { return rating; }
    public void setRating(double rating) { this.rating = rating; }

    public int getReviews() { return reviews; }
    public void setReviews(int reviews) { this.reviews = reviews; }

    public String getImage() { return image; }
    public void setImage(String image) { this.image = image; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public List<String> getFeatures() { return features; }
    public void setFeatures(List<String> features) { this.features = features; }

    public List<Specification> getSpecifications() { return specifications; }
    public void setSpecifications(List<Specification> specifications) { this.specifications = specifications; }
}
