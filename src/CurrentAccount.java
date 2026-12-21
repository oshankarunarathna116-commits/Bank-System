public class CurrentAccount extends Account{
    private double overdraftLimit;

    public CurrentAccount(String accountNumber,String holderName,double initialBalance,double overdraftLimit){
        super(accountNumber, holderName, initialBalance);
        this.overdraftLimit = overdraftLimit;    
    }

    @Override
    public void withdraw(double amount){
        if(amount > 0 && (balance+overdraftLimit)>amount){
            balance -= amount;
            System.out.println("Withdrawn Rs. " + amount + " | Remaining Balance: Rs. " + balance);
        }else{
            System.out.println("Withdrawal is failed");
        }
    }
}