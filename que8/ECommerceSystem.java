package Creational.Factory.que8;

interface Processor{
    boolean process();
}

interface Invoice{
    void invoice();
}

interface RefundHandler{
    void refund();
}

interface Ecosystem{
    Processor createProcessor();
    Invoice createInvoice();
    RefundHandler createRefund();
}

class PayPalProcessor implements Processor{
    public boolean process(){
        System.out.println("PayPal Processor");
        return true;
    }
}

class StripeProcessor implements Processor{
    public boolean process(){
        System.out.println("Stripe Processor");
        return true;
    }
}

class PayPalInvoice implements Invoice{
    public void invoice(){
        System.out.println("PayPal Invoice");
    }
}

class StripeInvoice implements Invoice{
    public void invoice(){
        System.out.println("Stripe Invoice");
    }
}

class PayPalRefund implements RefundHandler{
    public void refund(){
        System.out.println("PayPal Refund");
    }
}

class StripeRefund implements RefundHandler{
    public void refund(){
        System.out.println("Stripe Refund");
    }
}

class PayPalEcosystem implements Ecosystem{
    public Processor createProcessor(){
        return new PayPalProcessor();
    }
    public Invoice createInvoice(){
        return new PayPalInvoice();
    }
    public RefundHandler createRefund(){
        return new PayPalRefund();
    }
}

class StripeEcosystem implements Ecosystem{
    public Processor createProcessor(){
        return new StripeProcessor();
    }
    public Invoice createInvoice(){
        return new StripeInvoice();
    }
    public RefundHandler createRefund(){
        return new StripeRefund();
    }
}

class Application{
    private final Ecosystem ecosystem;
    private Processor processor;
    public Application(Ecosystem ecosystem) {
        this.ecosystem = ecosystem;
    }
    public void transaction() {
        processor = ecosystem.createProcessor();
        boolean success = processor.process();
        if(success) {
            Invoice invoice = ecosystem.createInvoice();
            invoice.invoice();
        }
        else {
            System.out.println("Payment failed — initiating refund.");
            RefundHandler refund = ecosystem.createRefund();
            refund.refund();
        }
    }
}

public class ECommerceSystem {
    public static Ecosystem getEcosystem(String type){
        return switch (type.toLowerCase()) {
            case "paypal" -> new PayPalEcosystem();
            case "stripe" -> new StripeEcosystem();
            default -> throw new RuntimeException("Unsupported Ecosystem type: " + type);
        };
    }

    public static void main(String[] args) {
        Ecosystem ecosystem = getEcosystem("PAYPAL");
        Application app = new Application(ecosystem);
        app.transaction();
    }
}
