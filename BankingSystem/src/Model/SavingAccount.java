package Model;

public class SavingAccount extends Account{

    public void withdraw(double amount)
    {
        if(getBalance()>=amount)
        {
            setBalance(getBalance()-amount);
        }
        else{
            throw new IllegalArgumentException("Insufficient Balance");
        }
    }

}
