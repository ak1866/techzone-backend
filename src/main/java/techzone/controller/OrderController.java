// 2. OrderController.java (Updated with @GetMapping("/all"))
package techzone.controller;

import techzone.model.Cart;
import techzone.model.Order;
import techzone.repository.CartRepository;
import techzone.repository.OrderRepository;
import org.springframework.web.bind.annotation.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/orders")
@CrossOrigin(origins = "*")

public class OrderController {

    private final OrderRepository orderRepo;
    private final CartRepository cartRepo;

    public OrderController(OrderRepository orderRepo, CartRepository cartRepo) {
        this.orderRepo = orderRepo;
        this.cartRepo = cartRepo;
    }

    @GetMapping("/all")
    public List<Order> getAllOrders() {
        return orderRepo.findAll();
    }

    @PostMapping("/checkout/{userId}")
    @SuppressWarnings("unchecked")
    public Order checkout(@PathVariable String userId, @RequestBody Map<String, Object> payload) {
        Cart cart = cartRepo.findByUserId(userId)
                .orElseThrow(() -> new RuntimeException("Cart not found"));

        if (cart.getItems().isEmpty()) {
            throw new RuntimeException("Cannot checkout an empty cart");
        }

        double total = cart.getItems().stream()
                .mapToDouble(i -> i.getProduct().getPrice() * i.getQuantity())
                .sum();

        Order order = new Order();
        order.setUserId(userId);
        order.setCustomer((Map<String, String>) payload.get("customer"));
        order.setItems(new ArrayList<>(cart.getItems()));
        order.setTotalAmount(total);
        order.setPaymentMethod(String.valueOf(payload.getOrDefault("paymentMethod", "COD")));

        Order savedOrder = orderRepo.save(order);

        // Clear MongoDB cart after saving order
        cart.getItems().clear();
        cartRepo.save(cart);

        return savedOrder;
    }
}
