package br.com.infnet;

import br.com.infnet.domain.Client;
import br.com.infnet.domain.Item;
import br.com.infnet.domain.Order;
import br.com.infnet.infra.EmailService;
import br.com.infnet.service.NotificationService;
import br.com.infnet.service.OrderService;
import br.com.infnet.ui.InvoicePrinter;

public class App {
    public static void main(String[] args) {
        // Configuração da Injeção de Dependência
        NotificationService notificationService = new EmailService();
        InvoicePrinter invoicePrinter = new InvoicePrinter();
        OrderService orderService = new OrderService(notificationService, invoicePrinter);

        // Criação dos dados do pedido
        Client client = new Client("João", "joao@email.com");
        Order order = new Order(client);
        order.addItem(new Item("Notebook", 1, 3500.0));
        order.addItem(new Item("Mouse", 2, 80.0));

        // Processamento do pedido
        orderService.processOrder(order);
    }
}
