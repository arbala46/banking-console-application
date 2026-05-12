package Model;

import Enums.TransactionsType;

public class Transaction {

    TransactionsType type;
    double amount;

    public TransactionsType getType() {
        return type;
    }

    public void setType(TransactionsType type) {
        this.type = type;
    }

    public double getAmount() {
        return amount;
    }

    public void setAmount(double amount) {
        this.amount = amount;
    }
}
