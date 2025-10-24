package view;

import model.Invoice;
import model.Item;
import model.InvoiceNot;

public class Main {
    public static void main(String[] args) {
        
        Invoice invoice = new Invoice("Guilherme Henrique");
        invoice.addItem(new Item("Camiseta", 2, 50));
        invoice.addItem(new Item("Shorts", 3, 30));

        InvoiceNot notifier = new InvoiceNot();
        notifier.sendByEmail("guilherme@email.com", invoice);
    }
}
