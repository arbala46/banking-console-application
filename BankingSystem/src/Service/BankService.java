package Service;

import Enums.TransactionsType;
import ExceptionHandling.InsufficientBalanceException;
import ExceptionHandling.InvalidAccountException;
import Interface.BankingOperations;
import Model.*;

import java.util.*;

public class BankService implements BankingOperations {


    Map<Integer, Account> customerList = new HashMap<>();

    public Account createAccount(Scanner sc, String type)
{
    Account ob;
    if(type.equals("SAVINGS")) {
        ob = new SavingAccount();
    }else if(type.equals("CURRENT"))
    {
        ob = new CurrentAccount();
    }
    else {
        throw new IllegalArgumentException("Invalid Account type");
    }
    sc.nextLine();

    while(true) {
            System.out.println("Enter Your Name: ");
            String customerName = sc.nextLine().trim();
        try {
            ob.setCustomerName(customerName);
            break;
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }
    }

    while(true) {
        System.out.println("Enter Your PIN: ");
        int pin = sc.nextInt();
        try {
            ob.setPin(pin);
            break;
        }
        catch (IllegalArgumentException e)
        {
            System.out.println(e.getMessage());
        }
    }

    while(true) {
        System.out.println("Enter Your Phone number: ");
        long phoneNumber = sc.nextLong();
        try {
            ob.setPhoneNumber(phoneNumber);
            break;
        }catch (IllegalArgumentException e)
        {
            System.out.println(e.getMessage());
        }
    }

    int cusID = Account.getCustomerNumber();
    ob.setCustomerID(cusID);

    int bankAcc = Account.getBankAccnumber();
    ob.setAccountNumber(bankAcc);
    ob.setBalance(0);

    customerList.put(bankAcc,ob);
    Account.setCustomerNumber(cusID+1);
    Account.setBankAccnumber(bankAcc+1);

    return ob;

}

public Account loginCheck(int accNo, int pin)
{
   Account b = findAcc(accNo);
   if(b!=null && b.getPin()==pin)
   {
       return b;
   }
   return null;
}

public Account findAcc(int AccNo)
{
        if(customerList.containsKey(AccNo))
        {
            return customerList.get(AccNo);
        }

    return null;
}

public boolean depositAccount(Account currentUser, Scanner sc)
{

    if(currentUser==null)
    {
        throw new InvalidAccountException("User not exist");
    }
        System.out.println("Welcome " + currentUser.getCustomerName());
        while(true)
        {
            System.out.println("Enter the amount to deposit: ");
            if(!sc.hasNextDouble())
            {
                sc.next();
                System.out.println("Invalid Amount");
                continue;
            }
            double depositamt = sc.nextDouble();
            double currentamt = currentUser.getBalance();

            if(depositamt<=0) {
                System.out.println("Amount Must be positive");
                continue;
            }


            currentUser.setBalance(currentamt + depositamt);


            Transaction t = new Transaction();
            t.setType(TransactionsType.DEPOSIT);
            t.setAmount(depositamt);
            currentUser.getTransactionHistory().add(t);
            break;
            }
    return true;
}

public Account withdrawAccount(Account currentUser, Scanner sc)
{

    if(currentUser==null) {
        throw new InvalidAccountException("User Not Exist");
    }
        System.out.println("Welcome " + currentUser.getCustomerName());

        while (true) {
            System.out.println("Enter the amount to withdraw: ");
            if(!sc.hasNextDouble())
            {
                sc.next();
                System.out.println("Invalid Amount");
                continue;
            }
            double withdarwamt = sc.nextDouble();

            if(withdarwamt<=0) {
                System.out.println("Amount Must be positive");
                continue;
            }


            currentUser.withdraw(withdarwamt);

            Transaction t = new Transaction();
            t.setType(TransactionsType.WITHDRAW);
            t.setAmount(withdarwamt);
            currentUser.getTransactionHistory().add(t);
            break;
        }
        return currentUser;
    }



public Account transferAmt(Account currentUser, int recevier, Scanner sc)
{

    Account r = findAcc(recevier);

    if( currentUser ==null) {
        throw new InvalidAccountException("Sender Account not exist");
    }else if(r==null)
    {
        throw new InvalidAccountException("Receiver Account not exist");
    }

        if(currentUser.getAccountNumber()==recevier)
        {
            throw new InvalidAccountException("Self Transfer Not Allowed!");
        }


        while(true) {
            System.out.println("Enter the amount to transfer: ");
            if(!sc.hasNextDouble())
            {
                sc.next();
                System.out.println("Invalid Amount!");
                continue;
            }
            double transferAmt = sc.nextDouble();
            double senderBalance = currentUser.getBalance();
            double recevierBal = r.getBalance();

            if(transferAmt<=0)
            {
                System.out.println("Amount must be greater than 0!");
                continue;
            }

            if (currentUser.getBalance()<transferAmt) {
                throw new InsufficientBalanceException("Insufficient Balance");
            }
                r.setBalance(recevierBal + transferAmt);
                currentUser.setBalance(senderBalance - transferAmt);
                Transaction t = new Transaction();
                t.setType(TransactionsType.TRANSFER);
                t.setAmount(transferAmt);
                currentUser.getTransactionHistory().add(t);

                Transaction t1 = new Transaction();
                t1.setType(TransactionsType.CREDIT);
                t1.setAmount(transferAmt);
                r.getTransactionHistory().add(t1);

                System.out.println("Transfer Successful");
                break;

        }
    return currentUser;

}


public void transactionHistory(Account currentUser)
{

    if(currentUser!=null)
    {
        if(!currentUser.getTransactionHistory().isEmpty()) {
            for (Transaction t : currentUser.getTransactionHistory()) {

                System.out.println("Type: " + t.getType() + " | " + "Amount: " + t.getAmount());
            }
        }
        else {
            System.out.println("No Transaction Happened!");
        }
    }
    else {
        System.out.println("User Not Exist");
    }

}

public Map<Integer, Account> allAccDetails()
{
            return customerList;
}

}
