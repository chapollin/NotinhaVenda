package model;

import java.util.ArrayList;
import java.util.List;

public class Sale {
	private List<SaleItem> items;

	public Sale() {
		items = new ArrayList<>();
	}

	public void addProduct(Product product, int amount) {
		if (product == null)
			throw new IllegalArgumentException("Produto inválido.");
		if (amount <= 0)
			throw new IllegalArgumentException("Quantidade deve ser maior que zero.");
		
		items.add(new SaleItem(product, amount));
	}

	public double getTotalAmount() {
		double totalAmount = 0;

		for (SaleItem saleItem : items)
			totalAmount += saleItem.getTotalAmount();

		return totalAmount;
	}

	public List<SaleItem> getItems() {
		return List.copyOf(items);
	}
}
