package view;

import model.Product;
import model.Sale;
import model.SalePresenter;

public class Main {
	public static void main(String[] args) {
		Sale sale = new Sale(); // A Main conhece apenas Sale
		sale.addProduct(new Product("Pileco Nobre", 30.0), 5);
		sale.addProduct(new Product("Malta", 4.50), 2);
		
		SalePresenter presenter = new ConsoleSalePresenter();
		presenter.show(sale);
	}
}
