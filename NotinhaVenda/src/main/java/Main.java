import model.*;
import view.ReceiptPrinter;

public class Main {
    public static void main(String[] args) {
        Inventory inventory = new Inventory();
        Sale sale = new Sale();

        // Adiciona quantidades simuladas de produtos
        for (Product product : inventory.getAllProducts().values()) {
            int randomQuantity = (int) (Math.random() * 5) + 1; // entre 1 e 5 unidades
            sale.addProduct(product, randomQuantity);
        }

        new ReceiptPrinter().printReceipt(sale);
    }
}
