package structuralPatterns.adaptar;

public class Adaptar {

    interface PaymentGateway {
        void pay(String orderId, double amount);
    }

    class PayUGateway implements PaymentGateway {

        public void pay(String orderId, double amount) {
            System.out.println("Payment of " + amount + " for orderId " + orderId);
        }
    }

    // this is incompatible with the payment gateway, so we will implement an
    // adaptar
    class RazorPayAPI {
        public void makePayment(String invoiceId, double amountInRupees) {
            System.out.println("Payment of " + amountInRupees + " for invoiceid " + invoiceId);
        }
    }

    class RazorPayAPIAdaptar implements PaymentGateway {
        private RazorPayAPI razorPayAPI;

        RazorPayAPIAdaptar() {
            this.razorPayAPI = new RazorPayAPI();
        }

        public void pay(String orderId, double amount) {
            this.razorPayAPI.makePayment(orderId, amount);
        }
    }

    class checkoutService {
        private PaymentGateway paymentGateway;

        checkoutService(PaymentGateway paymentGateway) {
            this.paymentGateway = paymentGateway;
        }

        public void checkout(String orderId, double amount) {
            paymentGateway.pay(orderId, amount);
        }
    }
}


// When to use ?
// When we want to use an existing class but it's interface does not make the one we need 
// We want to resue the legacy code without modifying it 
// You are integrating third party APIs on external services 

// Pros 
// code reusability 
// code extensibility 
// Minimize changes to client code 
// Helps with integrating third party 

// Cons 
// adds extra layer of abstraction 
// can lead to overuse of adapters making the system harder to understand 