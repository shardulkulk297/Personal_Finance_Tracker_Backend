package com.app.pft.service;

import com.app.pft.entity.Contact;
import com.app.pft.entity.Loan;
import com.app.pft.entity.LoanRepayment;
import com.app.pft.entity.enums.LoanStatus;
import com.app.pft.repository.ContactRepository;
import com.app.pft.repository.FinancerRepository;
import com.app.pft.repository.LoanRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Service
public class LoanService {

    @Autowired
    private FinancerRepository financerRepository;
    @Autowired
    private ContactRepository contactRepository;

    @Autowired
    private LoanRepository loanRepository;
    public Loan createLoan(Loan loan, String username) {

        loan.setFinancer(financerRepository.getByUsername(username));
        loan.setLoanStatus(LoanStatus.ACTIVE);
        loan.setStartDate(LocalDate.now());
        loan.setContact(contactRepository.save(loan.getContact()));
        loan.setUpdatedAt(LocalDateTime.now());

        return loanRepository.save(loan);
    }

    public Loan updateLoanStatus(Loan loan){
        loan.setUpdatedAt(LocalDateTime.now());
        return loanRepository.save(loan);
    }
}
