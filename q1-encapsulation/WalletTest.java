/*
 * Name:Anass Abdallah
 * Student ID:22486389
 * Question: 1
 */
public class WalletTest{
public static void main(String[] args) {

    MoMoWallet wallet1 = new MoMoWallet(
        "Anass Abdallah", "0505146845", "2278"
    );

    MoMoWallet wallet2 = new MoMoWallet(
"Fati Anass","0550342952", "1240"
    );
    System.out.println("Mobile Money Tests");

    System.out.println("Valid Deposit:" + wallet1.deposit (3000));

    System.out.println("Invalid Deposit:" + wallet1.deposit(0));
    
    System.out.println("Wrong Pin Withdrawal Attempt:" + wallet1.withdraw(500, "1223") );

    System.out.println("Successful Withdrawal:" + wallet1.withdraw(300, "2278"));

    System.out.println("Wallet To Wallet Transfer:" + wallet1.transfer(wallet2, 700, "2278"));

    System.out.println("Withdrawal Above Available Balance:" + wallet1.withdraw(7500, "2278") ); 

    System.out.println("Change Pin:" + wallet1.changePin("2278", "3030"));

    System.out.println("Withdrawal Exceeding Daily Limit:" + wallet1.withdraw(4500, "3030"));

    System.out.println("Invalid Phone Number:");
    
    try{
        MoMoWallet wallet3 = new MoMoWallet("Invalid User", "1234765901", "3214");
        System.out.println(wallet3);
    }
    catch(IllegalArgumentException e){
        System.out.println("Error Occured:" + e.getMessage());
    }
System.out.println("Final Wallet Details");

System.out.println(wallet1);
System.out.println(wallet2);

System.out.println("Total Transactions By Abdallah:"+ wallet1.getTransactionCount());

System.out.println("Total Transactions By Fati:"+ wallet2.getTransactionCount());
}
}