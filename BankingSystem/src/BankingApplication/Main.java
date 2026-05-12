        package BankingApplication;

        import ExceptionHandling.InsufficientBalanceException;
        import ExceptionHandling.InvalidAccountException;
        import Interface.BankingOperations;
        import Model.Account;
        import Service.BankService;

        import java.util.Map;
        import java.util.Scanner;

        public class Main {

            public static void main(String[] args) {

                BankingOperations service = new BankService();
                while (true) {
                    Account currentUser = null;
                    Scanner sc = new Scanner(System.in);
                    System.out.println("****** Welcome to BG Bank ********");

                    while (currentUser == null) {
                        System.out.println("1.Login");
                        System.out.println("2.Create Account");

                        int enrty = sc.nextInt();
                        switch (enrty) {
                            case 1:
                                System.out.println("Please Enter Your Account Number : ");
                                int accNo = sc.nextInt();
                                System.out.println("Please Enter Your PIN : ");
                                int pin = sc.nextInt();
                                currentUser = service.loginCheck(accNo, pin);
                                if (currentUser != null) {
                                    System.out.println("Login Successfully!");
                                } else {
                                    System.out.println("Kindly create an account");
                                }

                                break;
                            case 2:
                                System.out.println("Welcome to Account Creation page!");
                                System.out.println("*****Select Account Type*****");
                                System.out.println("1.Savings Account");
                                System.out.println("2.Current Account");
                                int savingsAcc = sc.nextInt();
                                switch (savingsAcc)
                                {
                                    case 1:
                                        try {
                                            currentUser = service.createAccount(sc, "SAVINGS");
                                        }catch (IllegalArgumentException e)
                                        {
                                            System.out.println(e.getMessage());
                                        }
                                        System.out.println("Successfully Your Savings Account has been created!");
                                        System.out.println("***Your CustomerID is***: " + currentUser.getCustomerID());
                                        System.out.println("***Your Account Number is***: " + currentUser.getAccountNumber());
                                        System.out.println("*******************");
                                        break;

                                    case 2:
                                        try {
                                            currentUser = service.createAccount(sc, "CURRENT");
                                        }
                                        catch (IllegalArgumentException e)
                                        {
                                            System.out.println(e.getMessage());
                                        }
                                        System.out.println("Successfully Your Current Account has been created!");
                                        System.out.println("***Your CustomerID is***: " + currentUser.getCustomerID());
                                        System.out.println("***Your Account Number is***: " + currentUser.getAccountNumber());
                                        System.out.println("*******************");
                                        break;

                                    default:
                                        System.out.println("Invalid Account type");
                                }
                                currentUser=null;

                                break;

                            default:
                                System.out.println("Choose an correct choice!");
                        }
                    }

                    while (true) {
                        System.out.println();
                        System.out.println("Hi "+currentUser.getCustomerName()+" Please choose your choice from below menu!");
                        System.out.println("1.Deposit Money");
                        System.out.println("2.Withdraw Money");
                        System.out.println("3.Display Account Details");
                        System.out.println("4.Transfer Amount");
                        System.out.println("5.Transaction History");
                        System.out.println("6.Display All Accounts");
                        System.out.println("7.Logout");
                        System.out.println("8.Exit");

                        int choice = sc.nextInt();

                        switch (choice) {
                            case 1:
                                try {
                                    boolean deposit = service.depositAccount(currentUser, sc);
                                    System.out.println("Amount has been successfully deposited, your current balance is: " + currentUser.getBalance());
                                }
                                catch (InvalidAccountException | IllegalArgumentException e)
                                {
                                    System.out.println(e.getMessage());
                                }
                                break;

                            case 2:
                                try {
                                    currentUser = service.withdrawAccount(currentUser, sc);
                                    System.out.println("Withdraw successful, your current balance is: " + currentUser.getBalance());
                                }
                                catch (InsufficientBalanceException | IllegalArgumentException e)
                                {
                                    System.out.println(e.getMessage());
                                }
                                break;

                            case 3:
                                if (currentUser != null) {
                                    System.out.println("1.Name : " + currentUser.getCustomerName());
                                    System.out.println("2.Account Number : " + currentUser.getAccountNumber());
                                    System.out.println("3.Customer ID : " + currentUser.getCustomerID());
                                    System.out.println("4.Phone Number : " + currentUser.getPhoneNumber());
                                    System.out.println("5.Current Balance : " + currentUser.getBalance());
                                }
                                break;

                            case 4:
                                System.out.println("Enter receiver Account Number: ");

                                if(!sc.hasNextInt())
                                {
                                  sc.next();
                                  System.out.println("Invalid Account Number");
                                }else {
                                    int recevier = sc.nextInt();
                                    try {
                                        currentUser = service.transferAmt(currentUser, recevier, sc);
                                        System.out.println("Your Current Balance is : " + currentUser.getBalance());
                                    } catch (InvalidAccountException | InsufficientBalanceException e) {
                                        System.out.println(e.getMessage());
                                    }
                                }
                                break;

                            case 5:
                                service.transactionHistory(currentUser);
                                break;

                            case 6:
                                Map<Integer, Account> li = service.allAccDetails();

                                if (li == null||li.isEmpty()) {
                                    System.out.println("No results found");
                                } else {
                                    System.out.println("Account Number | Name | Balance|");
                                    for (Account b : li.values()) {
                                        System.out.println(
                                                b.getAccountNumber() + " | " +
                                                        b.getCustomerName() + " | " +
                                                        b.getBalance()
                                        );
                                    }
                                }
                                break;

                            case 7:
                                System.out.println("Logout Successfully!");
                                break;

                            case 8:
                                System.out.println("Have a nice day : )");
                                return;

                            default:
                                System.out.println("None of the choice! Please select a correct option");
                        }
                        if(choice==7)
                        {
                            break;
                        }
                    }
                }
            }

        }
