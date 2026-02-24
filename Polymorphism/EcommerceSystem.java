import java.util.Scanner;


class Payment {
    protected double amount;

    Payment(double amount) {
        this.amount = amount;
    }


    double calculateFinalAmount() {
        return amount;
    }
}

class CreditCard extends Payment {

    CreditCard(double amount) {
        super(amount);
    }


    double calculateFinalAmount() {
        double fee = amount * 0.05; // 5% processing fee
        return amount + fee;
    }
}


class GCash extends Payment {

    GCash(double amount) {
        super(amount);
    }

    double calculateFinalAmount() {
        double fee = amount * 0.02; 
        return amount + fee;
    }
}


public class EcommerceSystem {
    public static void main(String[] args) {

        Scanner scan = new Scanner(System.in);

        System.out.print("Enter total purchase amount: ");
        double amount = scan.nextDouble();
        scan.nextLine(); 

        System.out.print("Enter payment method (credit/gcash): ");
        String method = scan.nextLine().toLowerCase();

        Payment payment; 

        if (method.equals("credit")) {
            payment = new CreditCard(amount);
        } else if (method.equals("gcash")) {
            payment = new GCash(amount);
        } else {
            System.out.println("Invalid payment method!");
            return;
        }

        double finalAmount = payment.calculateFinalAmount();

        System.out.println("\n--- PAYMENT SUMMARY ---");
        System.out.println("Original Amount: ₱" + amount);
        System.out.println("Final Amount (with processing fee): ₱" + finalAmount);
    }
}