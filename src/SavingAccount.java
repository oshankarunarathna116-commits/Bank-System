class SavingAccount extends Account{
    private static final double MIN_BALNACE = 1000.00;

    public SavingAccount(String accountNumber,String holderName,double initialBalance){
        super(accountNumber,holderName,initialBalance);
    }

    @Override
    public void withdraw(double amount){
        if(amount>0 && (balance - amount) >= MIN_BALNACE){
            balance -= amount;
            System.out.println("Withdrawn:Rs. " + amount + " | Remaining Balance:Rs. " + balance);
        }else{
            System.out.println("Withdrawal is failed");
        }
    }
}