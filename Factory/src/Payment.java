
interface PaymentMethod {
    void processPayment(double amount);
}


class CreditCardPayment implements PaymentMethod {
    @Override
    public void processPayment(double amount) {
        System.out.println("Processing Credit Card payment of $" + amount);
        System.out.println("Payment Successful via Credit Card!");
    }
}

class PayPalPayment implements PaymentMethod {
    @Override
    public void processPayment(double amount) {
        System.out.println("Processing PayPal payment of $" + amount);
        System.out.println("Payment Successful via PayPal!");
    }
}

class CryptoPayment implements PaymentMethod {
    @Override
    public void processPayment(double amount) {
        System.out.println("Processing Cryptocurrency payment of $" + amount);
        System.out.println("Payment Successful via Bitcoin!");
    }
}


class PaymentFactory {
    public static PaymentMethod getPaymentMethod(String methodType) {
        if (methodType == null) {
            return null;
        }

        if (methodType.equalsIgnoreCase("CreditCard")) {
            return new CreditCardPayment();
        } else if (methodType.equalsIgnoreCase("PayPal")) {
            return new PayPalPayment();
        } else if (methodType.equalsIgnoreCase("Crypto")) {
            return new CryptoPayment();
        }

        
        throw new IllegalArgumentException("Unsupported payment method: " + methodType);
    }
}


public class ECommercePaymentApp {
    public static void main(String[] args) {
        System.out.println("=== E-Commerce Checkout System ===\n");

        double checkoutAmount = 250.75;

        try {
          
            System.out.println("--- User selected PayPal ---");
            PaymentMethod payment1 = PaymentFactory.getPaymentMethod("PayPal");
            payment1.processPayment(checkoutAmount);

            System.out.println("\n-----------------------------------\n");

            
            System.out.println("--- User selected Crypto ---");
            PaymentMethod payment2 = PaymentFactory.getPaymentMethod("Crypto");
            payment2.processPayment(checkoutAmount);

        } catch (IllegalArgumentException e) {
            System.err.println(e.getMessage());
        }
    }
}