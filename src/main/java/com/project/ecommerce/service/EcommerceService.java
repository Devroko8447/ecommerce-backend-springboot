package com.project.ecommerce.service;

import com.project.ecommerce.model.*;
import com.project.ecommerce.repository.*;
import com.project.ecommerce.dto.*;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.*;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class EcommerceService {

    private final ProductRepository productRepo;
    private final UserRepository userRepo;
    private final OrderRepository orderRepo;

    // PRODUCT

    public Product addProduct(Product p) {
        return productRepo.save(p);
    }

    public List<Product> getProducts() {
        return productRepo.findAll();
    }

    public Product getProductById(Long id) {
        return productRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Product not found"));
    }


    public Product updateProduct(Long id, Product p) {

        Product existing = getProductById(id);

        existing.setName(p.getName());
        existing.setCategory(p.getCategory());
        existing.setPrice(p.getPrice());
        existing.setStock(p.getStock());

        return productRepo.save(existing);
    }

    public void deleteProduct(Long id) {

        if (!productRepo.existsById(id)) {
            throw new RuntimeException("Product not found");
        }

        productRepo.deleteById(id);
    }

    public List<Product> searchProducts(String name) {
        return productRepo.findByNameContainingIgnoreCase(name);
    }

    public List<Product> filterByCategory(String category) {
        return productRepo.findByCategory(category);
    }

    public Page<Product> paginate(int page, int size) {
        return productRepo.findAll(PageRequest.of(page, size));
    }

    // USER

    public User addUser(User u) {
        return userRepo.save(u);
    }

    // ORDER

    public OrderResponseDTO placeOrder(OrderRequestDTO dto) {

        User user = userRepo.findById(dto.getUserId())
                .orElseThrow(() -> new RuntimeException("User not found"));

        List<Product> products = productRepo.findAllById(dto.getProductIds());

        if (products.isEmpty()) {
            throw new RuntimeException("Products not found");
        }

        Order order = Order.builder()
                .user(user)
                .products(products)
                .status("PLACED")
                .build();

        Order saved = orderRepo.save(order);

        return mapToDTO(saved);
    }

    public List<OrderResponseDTO> getOrdersByUser(Long userId) {

        List<Order> orders = orderRepo.findByUserId(userId);

        return orders.stream()
                .map(this::mapToDTO)
                .toList();
    }

    private OrderResponseDTO mapToDTO(Order order) {

        return OrderResponseDTO.builder()
                .orderId(order.getId())
                .status(order.getStatus())
                .userName(order.getUser().getName())
                .products(order.getProducts()
                        .stream()
                        .map(Product::getName)
                        .toList())
                .build();
    }
}