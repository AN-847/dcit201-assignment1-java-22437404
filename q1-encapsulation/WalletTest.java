// Name: Apoga Nelly | Student ID: 22437404 | Question 1
public class WalletTest {
    public static void main(String[] args) {
        MoMoWallet wallet1 = new MoMoWallet("Ama Mensah", "0241234567", "1234");
        MoMoWallet wallet2 = new MoMoWallet("Kojo Asare", "0557654321", "4321");

        System.out.println("Valid deposit: " + wallet1.deposit(6000));
        System.out.println("Invalid deposit: " + wallet1.deposit(0));
        System.out.println("Wrong PIN withdrawal: " + wallet1.withdraw(500, "0000"));
        System.out.println("Successful withdrawal: " + wallet1.withdraw(500, "1234"));
        System.out.println("Transfer: " + wallet1.transfer(wallet2, 1000, "1234"));
        System.out.println("Withdrawal above balance: " + wallet2.withdraw(7000, "4321"));
        System.out.println("Withdrawal above daily limit: " + wallet1.withdraw(5000, "1234"));
        System.out.println("PIN change: " + wallet1.changePin("1234", "5678"));

        try {
            MoMoWallet invalidWallet = new MoMoWallet("Invalid User", "12345", "1234");
        } catch (IllegalArgumentException e) {
            System.out.println("Invalid phone caught: " + e.getMessage());
        }

        System.out.println(wallet1);
        System.out.println(wallet2);
    }
}
