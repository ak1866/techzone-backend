package techzone;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cache.annotation.EnableCaching;
import org.springframework.context.annotation.Bean;
import techzone.model.Product;
import techzone.model.Product.Specification;
import techzone.repository.ProductRepository;

import java.util.List;

@SpringBootApplication
@EnableCaching
public class TechzoneApplication {

	public static void main(String[] args) {
		SpringApplication.run(TechzoneApplication.class, args);
	}

	@Bean
	CommandLineRunner seedData(ProductRepository repo) {
		return args -> {
			if (repo.count() == 0) {
				repo.saveAll(List.of(
						new Product(
								1L, "Premium Smartphone", "Samsung", "Mobiles", 24999, 29999, 4.5, 1250,
								"https://images.unsplash.com/photo-1511707171634-5f897ff02aa9?w=500",
								"Experience powerful performance and stunning visuals with this premium smartphone.",
								List.of("8GB RAM", "128GB Storage", "50MP Camera", "5000mAh Battery"),
								List.of(new Specification("Brand", "Samsung"), new Specification("RAM", "8GB"), new Specification("Storage", "128GB"), new Specification("Display", "AMOLED"), new Specification("Battery", "5000mAh"))
						),
						new Product(
								2L, "Professional Laptop", "Dell", "Laptops", 54999, 59999, 4.7, 850,
								"https://images.unsplash.com/photo-1496181133206-80ce9b88a853?w=500",
								"A professional laptop for productivity and everyday computing.",
								List.of("8GB RAM", "512GB SSD", "Full HD Display"),
								List.of(new Specification("Brand", "Dell"), new Specification("RAM", "8GB"), new Specification("Storage", "512GB SSD"))
						),
						new Product(
								3L, "Wireless Headphones", "Sony", "Headphones", 2499, 3499, 4.3, 620,
								"https://images.unsplash.com/photo-1505740420928-5e560c06d30e?w=500",
								"Enjoy clear audio with comfortable wireless headphones.",
								List.of("Wireless Connectivity", "Noise Reduction", "Long Battery Life"),
								List.of(new Specification("Brand", "Sony"), new Specification("Type", "Wireless"))
						),
						new Product(
								4L, "Smart Watch Pro", "Apple", "Smart Watches", 3999, 4999, 4.2, 430,
								"https://images.unsplash.com/photo-1523275335684-37898b6baf30?w=500",
								"A stylish smartwatch for everyday convenience.",
								List.of("Fitness Tracking", "Heart Rate Monitor", "Notifications"),
								List.of(new Specification("Brand", "Apple"), new Specification("Type", "Smart Watch"))
						),
						new Product(
								5L, "Modern Television", "Samsung", "Televisions", 39999, 45999, 4.6, 750,
								"https://images.unsplash.com/photo-1593359677879-a4bb92f829d1?w=500",
								"Enjoy an immersive viewing experience with this modern television.",
								List.of("4K Display", "Smart TV", "High Quality Audio"),
								List.of(new Specification("Brand", "Samsung"), new Specification("Display", "4K"))
						),
						new Product(
								6L, "Android Smartphone", "OnePlus", "Mobiles", 29999, 34999, 4.4, 560,
								"https://images.unsplash.com/photo-1592750475338-74b7b21085ab?w=500",
								"A powerful Android smartphone with excellent performance.",
								List.of("8GB RAM", "128GB Storage", "Fast Charging"),
								List.of(new Specification("Brand", "OnePlus"), new Specification("RAM", "8GB"), new Specification("Storage", "128GB"))
						)
				));
			}
		};
	}
}
