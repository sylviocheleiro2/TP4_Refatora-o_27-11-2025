package br.com.infnet.service;

import br.com.infnet.domain.Order;
import br.com.infnet.ui.InvoicePrinter;

public class OrderService {
    private final NotificationService notificationService;
    private final InvoicePrinter invoicePrinter;

    public OrderService(NotificationService notificationService, InvoicePrinter invoicePrinter) {
        this.notificationService = notificationService;
        this.invoicePrinter = invoicePrinter;
    }

    public void processOrder(Order order) {
        invoicePrinter.print(order);
        notificationService.sendConfirmation(order.getClient(), "Pedido recebido! Obrigado pela compra.");
    }
}
