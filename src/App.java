// 1. ABSTRACTION: පොදු සැලැස්ම (කෙලින්ම Object හදන්න බෑ)
abstract class Account{
    // 2. ENCAPSULATION: දත්ත private කරලා ආරක්ෂා කිරීම
    private String accountNumber;
    private String holderName;
    protected double balance;

    public Account(String accountNumber,String holderName,double initialBalance){
        this.accountNumber = accountNumber;
        this.holderName = holderName;
        this.balance = initialBalance;// Child classes වලට විතරක් access කරන්න පුළුවන්
    }

    // Getters (දත්ත බලන්න විතරයි, කෙලින්ම වෙනස් කරන්න බෑ)
    public String getAccountNumber(){
        return accountNumber;
    }
    public String getHolderName(){
        return holderName;
    }
    public double getBalance(){
        return balance;
    }

    public void deposit(double amount){
        if(amount>0){
            balance += amount;
            System.out.println("Deposited: Rs. " + amount + " | New Balance: Rs. " + balance);
        }lse {
            System.out.println("Invalid deposit amount!");
        }
    }

    // Abstract method: එක එක ගිණුම් වර්ගය අනුව සල්ලි ගන්න විදිහ වෙනස් නිසා body එකක් නෑ
    public abstract void withdraw(double amount);

    public void displayInfo(){
        System.out.println("Account: " + accountNumber + "| Holder: " + holderName + "| Balance: Rs. " + balance );
    }
}

public class App {
    public static void main(String[] args) {
        System.out.println("Hello, World!");
    }
}
