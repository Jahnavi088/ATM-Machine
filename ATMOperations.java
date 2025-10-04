import java.util.Scanner;
import java.util.List;

public class ATMOperations {
  private static final Scanner scanner = new Scanner(System.in);
  public static Account authenticate(List<Account> accounts,String name,int pin){
     for(Account acc: accounts){
      if(acc.name.equalsIgnoreCase(name) && acc.pin == pin){
        return acc;
      }
     }
     return null;
  }
  public static void checkBalance(Account user){
    System.out.println("Your current balance is: $" + user.balance);
  }
  public static void deposit(Account user){
    System.out.print("Enter amount to deposit: $");
    double amount = scanner.nextDouble();
    user.balance += amount;
    user.transactions.add("Deposited: $" + amount);
    System.out.println("Successfully deposited $" + amount);
  }
  public static void withdraw(Account user){
    System.out.print("Enter amount to withdraw: $");
    double amount = scanner.nextDouble();
    if(amount <= user.balance){
      user.balance -= amount;
      user.transactions.add("Withdrew: $" + amount);
      System.out.println("Successfully withdrew $" + amount);
    }
    else{
      System.out.println("Insufficient funds. Transaction cancelled.");
    }
    }
  public static void viewTransactions(Account user){
    System.out.println("Transaction History:");
    if(user.transactions.isEmpty()){
      System.out.println("No transactions found.");
  }
    else{
      for(String transaction: user.transactions){
        System.out.println(transaction);
      }
    }
  }

}
