package view;

import model.Product;
import model.Sale;

public class ReceiptPrinter {

    public void printReceipt(Sale sale) {
        System.out.println("\n======= NOTINHA DE VENDA =======");
        System.out.printf("%-20s %-10s %-10s%n", "Produto", "Qtd", "Preço (R$)");
        System.out.println("----------------------------------------");

        for (var entry : sale.getSoldProducts().entrySet()) {
            Product product = entry.getKey();
            int quantity = entry.getValue();
            double total = product.getPrice() * quantity;

            System.out.printf("%-20s %-10d R$%-10.2f%n", product.getName(), quantity, total);
        }

        System.out.println("----------------------------------------");
        System.out.printf("TOTAL: R$%.2f%n", sale.getTotalValue());
        System.out.println("========================================");
    }
}
