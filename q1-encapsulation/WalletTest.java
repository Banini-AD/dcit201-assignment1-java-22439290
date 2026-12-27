/* 

Name: Banini Augustine Mawuli Davordzie
Student Id: 22439290
Question 1

*/
public class WalletTest {
    public static void main(String[] args) {
        MoMoWallet wallet1 = new MoMoWallet("Fredrick", "0242314300", "1234");
        MoMoWallet wallet2 = new MoMoWallet("Akua", "0243520020", "1423");

        // Valid Deposit
        System.out.println("Valid deposit: " + wallet1.deposit(100000));

        // Invalid Deposit
        System.out.println("Invalid deposit: " + wallet2.deposit(0));

        // Withdrawal with wrong PIN
        System.out.println("Withdraw with wrong PIN: " + wallet1.withdraw(1200, "1456"));

        // Successful Withdrawal
        System.out.println("Successful withdrawal: " + wallet1.withdraw(1200, "1234"));

        // Transfer between Wallets
        System.out.println("Transfer to Akua: " + wallet1.transfer(wallet2, 2500, "1234"));

        // Withdrawal larger than balance
        System.out.println("Withdraw larger than balance: " + wallet1.withdraw(100000, "1234"));

        // Withdrawal that breaks the daily 
        System.out.println("Withdraw breaking daily limit: " + wallet1.withdraw(2000, "1234"));

        // PIN change
        System.out.println("Change PIN: " + wallet1.changePin("1234", "5678"));

        

        // Print both wallets at the end
        System.out.println(wallet1);
        System.out.println(wallet2);

        // Invalid Phone Number 
            MoMoWallet wallet3 = new MoMoWallet("Micheal", "2560498", "2567");

            System.out.println(wallet3);
    }
}
