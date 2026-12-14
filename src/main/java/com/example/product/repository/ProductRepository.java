package com.example.product.repository;

import com.example.product.Product;

import java.util.List;
import java.util.Optional;

/**
 * TODO: Implement an in-memory repository containing at least seven products.
 * Include several categories and both available and unavailable products.
 *
 * After completing product.proto, import the generated Product message and
 * implement the methods below.
 */
public class ProductRepository {

    // TODO: Store products in an appropriate collection.

    private final List<Product> products = List.of(
            createProduct(1, "Laptop", "14 inch lightweight laptop", 25999.90, true, "Electronics", 4.7f),
            createProduct(2, "Wireless Headphones", "Noise cancelling headphones", 3499.00, true, "Electronics", 4.5f),
            createProduct(3, "Smartphone", "128 GB smartphone", 18999.00, false, "Electronics", 4.3f),
            createProduct(4, "Clean Code", "A handbook of agile software craftsmanship", 450.00, true, "Books", 4.8f),
            createProduct(5, "Design Patterns", "Elements of reusable object-oriented software", 520.00, false, "Books", 4.6f),
            createProduct(6, "Desk Lamp", "LED desk lamp with adjustable brightness", 349.90, true, "Home", 4.2f),
            createProduct(7, "Leather Wallet", "Genuine leather wallet", 599.00, true, "Accessories", 4.4f),
            createProduct(8, "Sunglasses", "UV protected sunglasses", 899.00, false, "Accessories", 4.1f)
    );

    private static Product createProduct(int id, String name, String description,
                                         double price, boolean available, String category, float rating) {
        return Product.newBuilder()
                .setProductId(id)
                .setName(name)
                .setDescription(description)
                .setPrice(price)
                .setAvailable(available)
                .setCategory(category)
                .setRating(rating)
                .build();
    }

    public Optional<com.example.product.Product> findById(int productId) {
        // TODO: Find and return a product by its ID.
        //throw new UnsupportedOperationException("TODO: implement findById");
        return products.stream()
                .filter(p -> p.getProductId() == productId)
                .findFirst();
    }

    public List<com.example.product.Product> findAll() {
        // TODO: Return all products.
        //throw new UnsupportedOperationException("TODO: implement findAll");
        return products;
    }

    public List<com.example.product.Product> findAvailable() {
        // TODO: Return only products whose available field is true.
        //throw new UnsupportedOperationException("TODO: implement findAvailable");
        return products.stream()
                .filter(Product::getAvailable)
                .toList();
    }
}
