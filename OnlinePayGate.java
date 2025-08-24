abstract class Payment {
    private double amount;

    public Payment(double amount) {
        if(amount <= 0) {
            throw new IllegalArgumentException("Amount must be positive");
        }
        this.amount = amount;
    }

    public double getAmount() {
        return amount;
    }

    public abstract void processPayment();
}

class CreditCard extends Payment {
    private String cardNumber;

    public CreditCard(double amount, String cardNumber) {
        super(amount);
        if(cardNumber == null || cardNumber.length() != 16) {
            throw new IllegalArgumentException("Invalid card number");
        }
        this.cardNumber = cardNumber;
    }

    @Override
    public void processPayment() {
        System.out.println("Processing Credit Card payment of $" + getAmount() + " with card " + cardNumber);
    }
}

class UPI extends Payment {
    private String upiId;

    public UPI(double amount, String upiId) {
        super(amount);
        if(upiId == null || !upiId.contains("@")) {
            throw new IllegalArgumentException("Invalid UPI ID");
        }
        this.upiId = upiId;
    }

    @Override
    public void processPayment() {
        System.out.println("Processing UPI payment of $" + getAmount() + " via " + upiId);
    }
}

class NetBanking extends Payment {
    private String bankId;

    public NetBanking(double amount, String bankId) {
        super(amount);
        if(bankId == null || bankId.isEmpty()) {
            throw new IllegalArgumentException("Invalid Bank ID");
        }
        this.bankId = bankId;
    }

    @Override
    public void processPayment() {
        System.out.println("Processing NetBanking payment of $" + getAmount() + " through bank " + bankId);
    }
}

public class OnlinePayGate {
    public static void main(String[] args) {
        try {
            Payment[] payments = {
                    new CreditCard(5000, "1234567812345678"),
                    new UPI(1500, "user@upi"),
                    new NetBanking(3000, "HDFC123")
            };

            for (Payment p : payments) {
                p.processPayment();
            }
        } catch(Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}

