package latihan5_dip.good;

// Concrete implementation of PaymentGateway using Stripe
public class PayPalPaymentGateway implements PaymentGateway {

    // TODO: Uncomment dan implementasikan

    @Override
    public String charge(String cardNumber, double amount) {
        System.out.println("[PayPalPaymentGateway] Processing payment via PayPal");
        System.out.println("[PayPalPaymentGateway] Charging " + amount + " to card: " + cardNumber);

        // Simulate Stripe API call
        String transactionId = "PAYPAL-TXN-" + System.currentTimeMillis();
        System.out.println("[PayPalPaymentGateway] Payment successful - Transaction ID: " + transactionId);

        return transactionId;
    }

}
