package techzone.model;

import lombok.Data;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import java.time.Instant;
import java.util.List;
import java.util.Map;

@Data
@Document(collection = "orders")
public class Order {
    @Id
    private String id;
    private String userId;
    private Map<String, String> customer;
    private List<CartItem> items;
    private double totalAmount;
    private String paymentMethod;
    private String status = "PLACED";
    private Instant createdAt = Instant.now();
}
