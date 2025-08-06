package com.hdfc.bank.models;

public abstract class Loan {

    private final int loanId;
    private String customerName;
    protected double loanAmount;
    public static final String BANK_NAME = "HDFC Life";

    public Loan(int loanId, String customerName, double loanAmount) {
        this.loanId = loanId;
        this.customerName = customerName;
        this.loanAmount = loanAmount;
    }

    public abstract double calculateEMI();

    public void printDetails(){
        System.out.println("Loan ID: " + loanId + " | Customer: " + customerName + " | Amount: " + loanAmount);
    }

    @Override
    public String toString() {
        return "Loan[loanId=" + loanId + ", customerName=" + customerName + ", loanAmount=" + loanAmount + "]";
    }

    public int getLoanId() {
        return loanId;
    }

    public String getCustomerName() {
        return customerName;
    }

    public void setCustomerName(String customerName) {
        this.customerName = customerName;
    }

    public double getLoanAmount() {
        return loanAmount;
    }

    public void setLoanAmount(double loanAmount) {
        this.loanAmount = loanAmount;
    }
}
