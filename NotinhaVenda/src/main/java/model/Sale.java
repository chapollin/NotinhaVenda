package model;

import java.util.HashMap;
import java.util.Map;

public class Sale {
    private final Map<Product, Integer> soldProducts = new HashMap<>();

    public void addProduct(Product product, int quantity) {
        soldProducts.put(product, quantity);
    }

    public Map<Product, Integer> getSoldProducts() {
        return soldProducts;
    }

    public double getTotalValue() {
        double total = 0;
        for (Map.Entry<Product, Integer> entry : soldProducts.entrySet()) {
            total += entry.getKey().getPrice() * entry.getValue();
        }
        return total;
    }
}
