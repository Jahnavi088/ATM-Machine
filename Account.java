import java.util.*;

public class Account {
  public String name;
  public int pin;
  public double balance;
  public List<String> transactions;

  public Account(String name,int pin,double balance){
    this.name = name;
    this.pin =pin;
    this.balance = balance;
    this.transactions = new ArrayList<>();


  }

}
