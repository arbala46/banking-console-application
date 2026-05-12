package Model;

public class CurrentAccount extends Account{

    private double overdraftLimit = 5000;

    public void withdraw(double amount)
    {
        if(getBalance()+overdraftLimit >= amount)
        {
            setBalance(getBalance()-amount);
        }else{
            throw new IllegalArgumentException("Overdraft Limit Exceeded! Your overdraft limit is: "+ overdraftLimit+" & your current Balance is : "+getBalance());
        }
    }

}
