package Interface;

import Model.Account;

import java.util.Map;
import java.util.Scanner;

public interface BankingOperations {

    public Account loginCheck(int accNo, int pin);
    public Account createAccount(Scanner sc, String type);
    public Account findAcc(int AccNo);
    public boolean depositAccount(Account currentUser, Scanner sc);
    public Account withdrawAccount(Account currentUser, Scanner sc);
    public Account transferAmt(Account currentUser, int receiverAcc, Scanner sc);
    public void transactionHistory(Account currentUser);
    public Map<Integer, Account> allAccDetails();



}
