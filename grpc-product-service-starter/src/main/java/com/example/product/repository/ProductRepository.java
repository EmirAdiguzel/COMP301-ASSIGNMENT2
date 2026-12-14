package com.example.product.repository;

import com.example.product.Product;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;


/**
 * TODO: Implement an in-memory repository containing at least seven products.
 * Include several categories and both available and unavailable products.
 *
 * After completing product.proto, import the generated Product message and
 * implement the methods below.
 */
public class ProductRepository {
    private final Map<Integer, Product> products = new LinkedHashMap<>();
    // TODO: Store products in an appropriate collection.
    public ProductRepository() {
        addProduct(1, "Mechanical Keyboard", "Tactile RGB mechanical keyboard", 89.99, true, "Electronics");
        addProduct(2, "Wireless Mouse", "Ergonomic rechargeable mouse", 45.50, true, "Electronics");
        addProduct(3, "USB-C Hub", "7-in-1 multiport adapter with HDMI", 34.00, false, "Accessories");
        addProduct(4, "27-Inch Monitor", "4K IPS display for productivity", 329.99, true, "Monitors");
        addProduct(5, "Laptop Stand", "Adjustable aluminum desk riser", 29.99, true, "Accessories");
        addProduct(6, "Noise-Cancelling Headphones", "Over-ear Bluetooth headphones", 199.00, false, "Audio");
        addProduct(7, "Webcam 1080p", "Full HD streaming camera with mic", 59.95, true, "Electronics");
    }

    private void addProduct(int id, String name, String description, double price, boolean available, String category) {
        Product product = Product.newBuilder()
                .setProductId(id)
                .setName(name)
                .setDescription(description)
                .setPrice(price)
                .setAvailable(available)
                .setCategory(category)
                .build();
        products.put(id, product);
    }


        public Optional<com.example.product.Product> findById ( int productId){
            // TODO: Find and return a product by its ID.
            return Optional.ofNullable(products.get(productId));
        }

        public List<com.example.product.Product> findAll () {
            // TODO: Return all products.
            return new ArrayList<>(products.values());
        }

        public List<com.example.product.Product> findAvailable () {
            // TODO: Return only products whose available field is true.
            return products.values().stream()
                    .filter(Product::getAvailable)
                    .collect(Collectors.toList());
        }
    }
