package view;

import java.time.LocalDate;
import model.Sale;
import model.SaleItem;
import model.SalePresenter;

public class ConsoleSalePresenter implements SalePresenter {

    @Override
    public void show(Sale sale) {
        System.out.println("======================================================");
        System.out.println("                     NOTA DE VENDA                    ");
        System.out.println("======================================================");
        System.out.println("Data: " + LocalDate.now());
        System.out.println("------------------------------------------------------");
        System.out.printf("%-18s %12s %8s %14s%n",
                "Produto", "Preço (R$)", "Qtd", "Subtotal (R$)");
        System.out.println("------------------------------------------------------");

        for (SaleItem item : sale.getItems()) {
            System.out.printf("%-18s %12.2f %8d %14.2f%n",
                    item.getProduct().getDescription(),
                    item.getProduct().getPrice(),
                    item.getAmount(),
                    item.getTotalAmount());
        }

        System.out.println("------------------------------------------------------");
        System.out.printf("%-38s %14.2f%n", "TOTAL DA VENDA:", sale.getTotalAmount());
        System.out.println("======================================================");
    }
}
