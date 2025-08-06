package com.hdfc.bank.models;

public class PersonalLoan extends Loan{

    private String purpose;

    public PersonalLoan(int loanId, String customerName, double loanAmount, String purpose) {
        super(loanId,customerName,loanAmount);
        this.purpose = purpose;
    }

    @Override
    public double calculateEMI() {
        return (getLoanAmount()/12) + 300;
    }

    public void printDetails(){
        super.printDetails();
        System.out.println("Purpose: " +purpose);
    }

    public void applyInsurance(){
        System.out.println("Personal Loan Insurance");
    }

    public void applyInsurance(String insuranceType){
        System.out.println("Applying " +insuranceType+ "insurance for home loan");
    }

    public String getPurpose() {
        return purpose;
    }

    public void setPurpose(String purpose) {
        this.purpose = purpose;
    }
}
