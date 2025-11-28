package br.com.infnet.domain;

import java.util.ArrayList;
import java.util.List;

public class Order {
    private final Client client;
    private final List<Item> items = new ArrayList<>();
    private final double discountRate = 0.1;

    public Order(Client client) {
        this.client = client;
    }

    public void addItem(Item item) {
        items.add(item);
    }

    public Client getClient() {
        return client;
    }

    public List<Item> getItems() {
        return new ArrayList<>(items); // Retorna uma cópia para proteger a lista original
    }

    public double getDiscountRate() {
        return discountRate;
    }

    public double calculateSubtotal() {
        return items.stream().mapToDouble(Item::getTotal).sum();
    }

    public double calculateDiscount() {
        return calculateSubtotal() * getDiscountRate();
    }

    public double calculateTotal() {
        return calculateSubtotal() - calculateDiscount();
    }
}
