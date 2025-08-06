package com.hdfc.bank.models;

public class HomeLoan extends Loan{

    private String propertyAddress;

    public HomeLoan(int loanId, String customerName, double loanAmount, String propertyAddress) {
        super(loanId,customerName,loanAmount);
        this.propertyAddress = propertyAddress;
    }

    @Override
    public double calculateEMI() {
        return (getLoanAmount()/12) + 500;
    }

    public void printDetails(){
        super.printDetails();
        System.out.println("Property Address: " +propertyAddress);
    }

    public void applyInsurance(){
        System.out.println("HomeLoan Insurance");
    }

    public void applyInsurance(String insuranceType){
        System.out.println("Applying " +insuranceType+ "insurance for home loan");
    }

    public String getPropertyAddress() {
        return propertyAddress;
    }

    public void setPropertyAddress(String propertyAddress) {
        this.propertyAddress = propertyAddress;
    }
}
