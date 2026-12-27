// Name: 
// Student ID: Your Student ID
// Question 1: Encapsulation - Test Program

public class WalletTest {
    public static void main(String[] args) {
        System.out.println("=== Q1: MoMoWallet Test ===");

        MoMoWallet ama = new MoMoWallet("Ama Mensah", "0241234567", "1234");
        MoMoWallet kwame = new MoMoWallet("Kwame Boateng", "0559876543", "4321");

        System.out.println("Valid deposit (2000.00): " + ama.deposit(2000.00));
        System.out.println("Invalid deposit (-50.00): " + ama.deposit(-50.00));
        System.out.println("Withdraw wrong PIN: " + ama.withdraw(100.00, "0000"));
        System.out.println("Successful withdraw (300.00): " + ama.withdraw(300.00, "1234"));
        System.out.println("Transfer 500.00 Ama -> Kwame: " + ama.transfer(kwame, 500.00, "1234"));
        System.out.println("Transfer to self (should fail): " + ama.transfer(ama, 100.00, "1234"));
        System.out.println("Transfer to null (should fail): " + ama.transfer(null, 100.00, "1234"));
        System.out.println("Withdraw > balance (5000.00): " + ama.withdraw(5000.00, "1234"));

        ama.deposit(5000.00);
        System.out.println("Withdraw breaking daily limit (4500.00): " + ama.withdraw(4500.00, "1234"));

        System.out.println("Change PIN (wrong old): " + ama.changePin("9999", "5678"));
        System.out.println("Change PIN (invalid new): " + ama.changePin("1234", "12"));
        System.out.println("Change PIN (valid): " + ama.changePin("1234", "5678"));

        try {
            new MoMoWallet("Invalid User", "12345", "1111");
        } catch (IllegalArgumentException e) {
            System.out.println("Caught invalid phone number: " + e.getMessage());
        }

        System.out.println("\nFinal Wallets:");
        System.out.println(ama + " | Transactions: " + ama.getTransactionCount());
        System.out.println(kwame + " | Transactions: " + kwame.getTransactionCount());
    }
}