package model;

import java.util.HashMap;
import java.util.Map;

public class Inventory {
    private final Map<String, Product> products = new HashMap<>();

    public Inventory() {
        addProduct("Manteiga", 5.00);
        addProduct("Arroz", 7.50);
        addProduct("Feijão", 6.20);
        addProduct("Café", 10.00);
        addProduct("Leite", 4.00);
        addProduct("Pão", 5.50);
        addProduct("Sabão em pó", 12.00);
    }

    private void addProduct(String name, double price) {
        products.put(name, new Product(name, price));
    }

    public Map<String, Product> getAllProducts() {
        return products;
    }
}
