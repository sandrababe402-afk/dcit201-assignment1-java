// Name: YOUR_NAME | Student ID: STUDENT_ID | Question 1
public class WalletTest {
    public static void main(String[] args) {
        MoMoWallet ama = new MoMoWallet("Ama Mensah", "0241234567", "1234");
        MoMoWallet kofi = new MoMoWallet("Kofi Boateng", "0209876543", "5678");

        System.out.println("Deposit 8000: " + ama.deposit(8000));
        System.out.println("Deposit -50: " + ama.deposit(-50));
        System.out.println("Withdraw with wrong PIN: " + ama.withdraw(100, "0000"));
        System.out.println("Withdraw 500: " + ama.withdraw(500, "1234"));
        System.out.println("Transfer 300 to Kofi: " + ama.transfer(kofi, 300, "1234"));
        System.out.println("Transfer to same wallet: " + ama.transfer(ama, 10, "1234"));
        System.out.println("Transfer to null: " + ama.transfer(null, 10, "1234"));
        System.out.println("Withdraw more than balance: " + ama.withdraw(100000, "1234"));
        // Already used 800 today, so 4500 more would pass the 5000 limit
        System.out.println("Withdraw 4500 (over daily limit): " + ama.withdraw(4500, "1234"));
        System.out.println("Change PIN with wrong old PIN: " + ama.changePin("0000", "4321"));
        System.out.println("Change PIN to 12: " + ama.changePin("1234", "12"));
        System.out.println("Change PIN to 4321: " + ama.changePin("1234", "4321"));
        System.out.println("Withdraw with old PIN: " + ama.withdraw(10, "1234"));

        try {
            new MoMoWallet("Bad Number", "12345", "1234");
        } catch (IllegalArgumentException e) {
            System.out.println("Caught: " + e.getMessage());
        }
        try {
            new MoMoWallet("Bad PIN", "0241234567", "12a4");
        } catch (IllegalArgumentException e) {
            System.out.println("Caught: " + e.getMessage());
        }

        System.out.println("Ama's transactions: " + ama.getTransactionCount());
        System.out.println("Kofi's transactions: " + kofi.getTransactionCount());
        System.out.println(ama);
        System.out.println(kofi);
    }
}
