package com.project.ecommerce.controller;

import com.project.ecommerce.dto.ApiResponse;
import com.project.ecommerce.dto.OrderRequestDTO;
import com.project.ecommerce.model.Product;
import com.project.ecommerce.service.EcommerceService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import java.util.List;
import com.project.ecommerce.model.*;
import org.springframework.data.domain.Page;
import com.project.ecommerce.dto.OrderResponseDTO;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
@RequiredArgsConstructor
public class EcommerceController {

    private final EcommerceService service;

    // PRODUCT

    @PostMapping("/products")
    public ResponseEntity<ApiResponse<Product>> add(@RequestBody Product p) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(new ApiResponse<>("Added", service.addProduct(p)));
    }

    @GetMapping("/products")
    public ResponseEntity<ApiResponse<List<Product>>> get() {
        return ResponseEntity.ok(new ApiResponse<>("All", service.getProducts()));
    }
    @GetMapping("/products/{id}")
    public ResponseEntity<ApiResponse<Product>> getById(@PathVariable Long id) {

        Product product = service.getProductById(id);

        return ResponseEntity.ok(
                new ApiResponse<>("Product found", product)
        );
    }

    @PutMapping("/products/{id}")
    public ResponseEntity<ApiResponse<Product>> update(@PathVariable Long id, @RequestBody Product p) {
        return ResponseEntity.ok(new ApiResponse<>("Updated", service.updateProduct(id, p)));
    }

    @DeleteMapping("/products/{id}")
    public ResponseEntity<ApiResponse<String>> delete(@PathVariable Long id) {
        service.deleteProduct(id);
        return ResponseEntity.ok(new ApiResponse<>("Deleted", null));
    }

    // SEARCH

    @GetMapping("/products/search")
    public ResponseEntity<ApiResponse<List<Product>>> search(@RequestParam String name) {
        return ResponseEntity.ok(new ApiResponse<>("Search", service.searchProducts(name)));
    }

    @GetMapping("/products/category")
    public ResponseEntity<ApiResponse<List<Product>>> filter(@RequestParam String category) {
        return ResponseEntity.ok(new ApiResponse<>("Filtered", service.filterByCategory(category)));
    }

    @GetMapping("/products/page")
    public ResponseEntity<ApiResponse<Page<Product>>> paginate(@RequestParam int page, @RequestParam int size) {
        return ResponseEntity.ok(new ApiResponse<>("Page", service.paginate(page, size)));
    }

    // USER

    @PostMapping("/users")
    public ResponseEntity<ApiResponse<User>> user(@RequestBody User u) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(new ApiResponse<>("User added", service.addUser(u)));
    }

    // ORDER

    @PostMapping("/orders")
    public ResponseEntity<ApiResponse<OrderResponseDTO>> order(@RequestBody OrderRequestDTO dto) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(new ApiResponse<>("Order placed", service.placeOrder(dto)));
    }

    @GetMapping("/orders/user/{userId}")
    public ResponseEntity<ApiResponse<List<OrderResponseDTO>>> getOrders(@PathVariable Long userId) {
        return ResponseEntity.ok(new ApiResponse<>("Orders", service.getOrdersByUser(userId)));
    }
}