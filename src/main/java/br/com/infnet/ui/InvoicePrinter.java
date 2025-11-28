package br.com.infnet.ui;

import br.com.infnet.domain.Item;
import br.com.infnet.domain.Order;

public class InvoicePrinter {
    public void print(Order order) {
        System.out.println("Cliente: " + order.getClient().getName());
        for (Item item : order.getItems()) {
            System.out.println(item.getQuantity() + "x " + item.getProduct() + " - R$" + item.getPrice());
        }
        System.out.println("Subtotal: R$" + order.calculateSubtotal());
        System.out.println("Desconto: R$" + order.calculateDiscount());
        System.out.println("Total final: R$" + order.calculateTotal());
    }
}
