package creationalPatterns.abstractFactory;

public class AbstractFactory {

    public interface PaymentGateway {
        void processPayment(double amount);
    }

    static class RazorpayGateway implements PaymentGateway {
        public void processPayment(double amount) {
            System.out.println("Processing razor pay gateway");
        }
    }

    static class PayUGateway implements PaymentGateway {
        public void processPayment(double amount) {
            System.out.println("Processing PayU Gateway");
        }
    }

    static class PayPal implements PaymentGateway {
        public void processPayment(double amount) {
            System.out.println("Processing PayPal gateway");
        }
    }

    static class Stripe implements PaymentGateway {
        public void processPayment(double amount) {
            System.out.println("Processing Stripe Gateway");
        }
    }

    public interface Invoice {
        void processInvoice();
    }

    static class GSTInvoice implements Invoice {
        public void processInvoice() {
            System.out.println("Processing GST invoice");
        }
    }

    static class USInvoice implements Invoice {
        public void processInvoice() {
            System.out.println("Processing US invoice");
        }
    }

    interface RegionFactory {
        PaymentGateway createPaymentGateway(String gatewayType);

        Invoice createInvoice();
    }

    public static class IndiaFactory implements RegionFactory {
        public PaymentGateway createPaymentGateway(String gatewayType) {
            if (gatewayType.equalsIgnoreCase("razorpay")) {
                return new RazorpayGateway();
            } else if (gatewayType.equalsIgnoreCase("payu")) {
                return new PayUGateway();
            } else {
                throw new IllegalArgumentException("Unsupported gateway for India: " + gatewayType);
            }
        }

        public Invoice createInvoice() {
            return new GSTInvoice();
        }
    }

    public static class USFactory implements RegionFactory {
        public PaymentGateway createPaymentGateway(String gatewayType) {
            if (gatewayType.equalsIgnoreCase("paypal")) {
                return new PayPal();
            } else if (gatewayType.equalsIgnoreCase("stripe")) {
                return new Stripe();
            } else {
                throw new IllegalArgumentException("Unsupported gateway for US" + gatewayType);
            }
        }

        public Invoice createInvoice() {
            return new USInvoice();
        }
    }

    public static class checkoutService {
        private PaymentGateway paymentGateway;
        private Invoice invoice;

        public checkoutService(RegionFactory factory, String gatewayType) {
            this.paymentGateway = factory.createPaymentGateway(gatewayType);
            this.invoice = factory.createInvoice();
        }

        public void completeOrder(double amount) {
            paymentGateway.processPayment(amount);
            invoice.processInvoice();
        }
    }

    public static void main(String[] args) {
        RegionFactory indiaFactory = new IndiaFactory();
        checkoutService indiaCheckout = new checkoutService(indiaFactory, "razorpay");
        indiaCheckout.completeOrder(2500.0);

        RegionFactory usFactory = new USFactory();
        checkoutService usCheckout = new checkoutService(usFactory, "paypal");
        usCheckout.completeOrder(100.0);
    }

}

// Pros
// It ensures consistency 
// Decouples the client from concrete implementation
// Promotes Open Close Principle 
// Scalable and flexible 
// Centralized object creation logic 

// Cons 
// Increased complexity 
// Over engineering 
// addition of more code 