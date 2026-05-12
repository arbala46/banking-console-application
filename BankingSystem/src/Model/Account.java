    package Model;

    import java.util.ArrayList;
    import java.util.List;

    public abstract class Account {

        private int pin;
        private int customerID;
        private String customerName;
        private int accountNumber;
        private double balance;
        private long phoneNumber;

        static int customerNumber=1000;
        static int bankAccnumber=5000;

        List<Transaction> transactionHistory = new ArrayList<>();

        public int getPin() {
            return pin;
        }

        public void setPin(int pin) {

            if(pin<1000||pin>9999)
            {
                throw new IllegalArgumentException("PIN Must be 4 digit!");
            }

            this.pin = pin;
        }

        public int getCustomerID() {
            return customerID;
        }

        public void setCustomerID(int customerID) {
            this.customerID = customerID;
        }

        public String getCustomerName() {
            return customerName;
        }

        public void setCustomerName(String customerName) {
            if(customerName==null|| customerName.trim().isBlank())
            {
                throw new IllegalArgumentException("Name is Mandatory!");
            }

            if(!customerName.matches("[A-Za-z ]+")){
                throw new IllegalArgumentException("Name must contain only alphabets");
            }

            this.customerName = customerName;
        }

        public int getAccountNumber() {
            return accountNumber;
        }

        public void setAccountNumber(int accountNumber) {
            this.accountNumber = accountNumber;
        }

        public double getBalance() {
            return balance;
        }

        public void setBalance(double balance) {

            this.balance = balance;
        }

        public long getPhoneNumber() {
            return phoneNumber;
        }

        public void setPhoneNumber(long phoneNumber) {

            String phone = String.valueOf(phoneNumber);
            if(phone.length()==10 && phone.matches("[6-9][0-9]{9}"))
            {
                this.phoneNumber = phoneNumber;
            }else {
                throw new IllegalArgumentException("Invalid Phone Number!");
            }

        }

        public static int getCustomerNumber() {
            return customerNumber;
        }

        public static void setCustomerNumber(int customerNumber) {
            Account.customerNumber = customerNumber;
        }

        public static int getBankAccnumber() {
            return bankAccnumber;
        }

        public static void setBankAccnumber(int bankAccnumber) {
            Account.bankAccnumber = bankAccnumber;
        }

        public List<Transaction> getTransactionHistory() {
            return transactionHistory;
        }

        public void setTransactionHistory(List<Transaction> transactionHistory) {
            this.transactionHistory = transactionHistory;
        }

        public abstract void withdraw(double amount);


    }
