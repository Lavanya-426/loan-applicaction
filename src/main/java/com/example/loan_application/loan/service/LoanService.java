package com.example.loan_application.loan.service;

import com.example.loan_application.loan.dto.LoanRequest;
import com.example.loan_application.loan.dto.LoanResponse;
import com.example.loan_application.loan.entity.Loan;
import com.example.loan_application.loan.entity.LoanStatus;
import com.example.loan_application.loan.repository.LoanRepository;
import com.example.loan_application.user.dto.UserResponse;
import com.example.loan_application.user.service.UserService;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.math.BigDecimal;
import java.util.List;

@Service
public class LoanService {

    private final LoanRepository loanRepository;
    private final UserService userService;
    private final LoanApprovalService loanApprovalService;

    private static final BigDecimal INTEREST_RATE =
            new BigDecimal("10.00");

    public LoanService(
            LoanRepository loanRepository,
            UserService userService,
            LoanApprovalService loanApprovalService) {

        this.loanRepository = loanRepository;
        this.userService = userService;
        this.loanApprovalService = loanApprovalService;
    }

    // creating loan
    @Transactional
    public LoanResponse createLoan(LoanRequest request) {

        UserResponse user = userService.getUserById(request.getUserId());

        //  create loan entity
        Loan loan = new Loan();

        loan.setUserId(user.getId());
        loan.setAmount(request.getAmount());
        loan.setTenureMonths(request.getTenureMonths());
        loan.setInterestRate(INTEREST_RATE);

        // determine loan approval status
        LoanStatus status = loanApprovalService.determineStatus(
                user.getMonthlyIncome(),
                user.getCreditScore(),
                request.getAmount()
        );

        loan.setStatus(status);

        // save to database
        Loan savedLoan = loanRepository.save(loan);

        return mapToResponse(savedLoan);
    }

    // get loan by id
    @Transactional(readOnly = true)
    public LoanResponse getLoanById(Long id) {

        Loan loan = loanRepository.findById(id)
                .orElseThrow(() ->
                        new ResponseStatusException(
                                HttpStatus.NOT_FOUND,
                                "Loan not found with id: " + id
                        )
                );

        return mapToResponse(loan);
    }

    // get all loans
    @Transactional(readOnly = true)
    public List<LoanResponse> getAllLoans() {

        return loanRepository.findAll()
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    // updating
    @Transactional
    public LoanResponse updateLoan(Long id, LoanRequest request) {

        // find existing loan
        Loan loan = loanRepository.findById(id)
                .orElseThrow(() ->
                        new ResponseStatusException(
                                HttpStatus.NOT_FOUND,
                                "Loan not found with id: " + id
                        )
                );

        // fetch the user and their financial details
        UserResponse user = userService.getUserById(request.getUserId());

        // update loan fields
        loan.setUserId(user.getId());
        loan.setAmount(request.getAmount());
        loan.setTenureMonths(request.getTenureMonths());
        loan.setInterestRate(INTEREST_RATE);

        // recalculate approval status using updated details
        LoanStatus status = loanApprovalService.determineStatus(
                user.getMonthlyIncome(),
                user.getCreditScore(),
                request.getAmount()
        );

        loan.setStatus(status);

        Loan updatedLoan = loanRepository.save(loan);

        return mapToResponse(updatedLoan);
    }

    // delete
    @Transactional
    public void deleteLoan(Long id) {

        Loan loan = loanRepository.findById(id)
                .orElseThrow(() ->
                        new ResponseStatusException(
                                HttpStatus.NOT_FOUND,
                                "Loan not found with id: " + id
                        )
                );

        loanRepository.delete(loan);
    }

    // entity to dto
    private LoanResponse mapToResponse(Loan loan) {

        return new LoanResponse(
                loan.getId(),
                loan.getUserId(),
                loan.getAmount(),
                loan.getTenureMonths(),
                loan.getInterestRate(),
                loan.getStatus(),
                loan.getCreatedAt()
        );
    }
}