package model.entities;

import model.exceptions.DomainException;

public class Account {
    private Integer number;
    private String holder;
    private Double balance;
    private Double withdrawLimit;

    public Account() {
    }

    public Account(Integer number, String holder, Double balance, Double withdrawLimit) {
        this.number = number;
        this.holder = holder;
        this.balance = balance;
        this.withdrawLimit = withdrawLimit;
    }

    public Integer getNumber() {
        return number;
    }

    public String getHolder() {
        return holder;
    }

    public void setHolder(String holder) {
        this.holder = holder;
    }

    public Double getBalance() {
        return balance;
    }

    public Double getWithdrawLimit() {
        return withdrawLimit;
    }

    public Double deposit(Double amount) {
        balance += amount;
        return balance;
    }

    public Double withdraw(Double amount) {
        if (amount > withdrawLimit) {
            throw new DomainException("Withdraw Error: This withdraw value is bigger than the limit.");
        } else if (amount > balance) {
            throw new DomainException("Withdraw Error: Not enough balance to withdraw.");
        } else {
            balance -= amount;
        }
        return balance;
    }
}
