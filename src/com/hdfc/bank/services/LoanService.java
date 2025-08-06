package com.hdfc.bank.services;

import com.hdfc.bank.models.HomeLoan;
import com.hdfc.bank.models.Loan;
import com.hdfc.bank.models.PersonalLoan;

public class LoanService {

    public void printEMIDetails(Loan loan){
        System.out.println("Bank: " + Loan.BANK_NAME);

        loan.printDetails();
        System.out.println("Calculated EMI: " + loan.calculateEMI());

        if (loan instanceof HomeLoan) {
            HomeLoan homeLoan = (HomeLoan) loan;
            System.out.println(homeLoan.getPropertyAddress());
            homeLoan.applyInsurance();

        } else if (loan instanceof PersonalLoan) {
            PersonalLoan personalLoan = (PersonalLoan) loan;
            System.out.println(personalLoan.getPurpose());
            personalLoan.applyInsurance();
        }
    }
}
