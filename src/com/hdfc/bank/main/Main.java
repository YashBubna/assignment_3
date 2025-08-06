package com.hdfc.bank.main;

import com.hdfc.bank.models.HomeLoan;
import com.hdfc.bank.models.Loan;
import com.hdfc.bank.models.PersonalLoan;
import com.hdfc.bank.services.LoanService;

import java.util.List;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Loan homeLoan = new HomeLoan(101, "Yash", 150000, "Mumbai");
        Loan personalLoan = new PersonalLoan(102, "Yash Bubna", 150000, "Medical Expenses");

        List<Loan> loans = List.of(homeLoan, personalLoan);

        LoanService loanService = new LoanService();

        for (Loan loan : loans) {
            loanService.printEMIDetails(loan);

            System.out.println("Implicit toString: " + loan);
            System.out.println("Explicit toString: " + loan.toString());

            System.out.println();
        }
    }
}