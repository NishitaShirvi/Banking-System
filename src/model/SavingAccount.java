package model;

import Interfaces.InterestBearing;

public class SavingAccount extends Account implements InterestBearing {

    public SavingAccount(int accountNumber, String customerName, double balance) {
        super(accountNumber, customerName, balance);
    }

    @Override
    public void addInterest() {
        balance = balance + (balance * 0.05);
    }
}