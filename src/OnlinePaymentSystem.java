public class OnlinePaymentSystem {

    // Payment interface
    interface Payment {
        void transfer(double amount);
    }

    // Different payment implementations
    static class CreditCardPayment implements Payment {
        public void transfer(double amount) {
            System.out.println("Transferring " + amount + " via Credit Card.");
        }
    }

    static class PayPalPayment implements Payment {
        public void transfer(double amount) {
            System.out.println("Transferring " + amount + " via PayPal.");
        }
    }

    static class EsewaPayment implements Payment {
        public void transfer(double amount) {
            System.out.println("Transferring " + amount + " via Esewa.");
        }
    }

    static class KhaltiPayment implements Payment {
        public void transfer(double amount) {
            System.out.println("Transferring " + amount + " via Khalti.");
        }
    }

    // Payment processor that works with any Payment
    static class PaymentProcessor {
        public void processPayment(Payment payment, double amount) {
            payment.transfer(amount);
        }
    }

    // Main method to test the system
    public static void main(String[] args) {
        PaymentProcessor processor = new PaymentProcessor();

        Payment creditCard = new CreditCardPayment();
        Payment paypal = new PayPalPayment();
        Payment esewa = new EsewaPayment();
        Payment khalti = new KhaltiPayment();

        processor.processPayment(creditCard, 500);
        processor.processPayment(paypal, 300);
        processor.processPayment(esewa, 200);
        processor.processPayment(khalti, 100);
    }
}
