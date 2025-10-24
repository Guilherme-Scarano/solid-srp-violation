package model;

public class InvoiceNot {

    public void sendByEmail(String email, Invoice invoice) {
        InvoiceForm formatter = new InvoiceForm();
        String formattedInvoice = formatter.format(invoice);
        
        System.out.println("Sending invoice to " + email + ":\n" + formattedInvoice);
    }
}
