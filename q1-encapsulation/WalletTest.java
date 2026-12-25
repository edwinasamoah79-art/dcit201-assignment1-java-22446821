// Name: Asamoah Edwin Mantey | Student ID: 22446821 | Question 1
public class WalletTest {
    public static void main(String[] args) {
        MoMoWallet ama = new MoMoWallet("Ama Mensah", "0594465113", "1234");
        MoMoWallet kofi = new MoMoWallet("Kofi Boateng", "0550329028", "5678");

        System.out.println("Deposit 10000: " + ama.deposit(10000));
        System.out.println("Deposit -50: " + ama.deposit(-50));
        System.out.println("Withdraw with wrong PIN: " + ama.withdraw(100, "0000"));
        System.out.println("Withdraw 500: " + ama.withdraw(500, "1234"));
        System.out.println("Transfer 300 to Kofi: " + ama.transfer(kofi, 300, "1234"));
        System.out.println("Transfer to null: " + ama.transfer(null, 10, "1234"));
        System.out.println("Transfer to self: " + ama.transfer(ama, 10, "1234"));
        System.out.println("Kofi withdraws 1000 (more than balance): " + kofi.withdraw(1000, "5678"));
        System.out.println("Withdraw 4500 (breaks daily limit): " + ama.withdraw(4500, "1234"));
        System.out.println("Change PIN with wrong old PIN: " + ama.changePin("0000", "4321"));
        System.out.println("Change PIN to 12ab: " + ama.changePin("1234", "12ab"));
        System.out.println("Change PIN to 4321: " + ama.changePin("1234", "4321"));

        try {
            new MoMoWallet("Bad Number", "12345", "1111");
        } catch (IllegalArgumentException e) {
            System.out.println("Caught: " + e.getMessage());
        }

        System.out.println(ama + " | transactions: " + ama.getTransactionCount());
        System.out.println(kofi + " | transactions: " + kofi.getTransactionCount());
    }
}
