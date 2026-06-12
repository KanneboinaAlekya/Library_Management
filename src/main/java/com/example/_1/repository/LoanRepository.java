package com.example._1.repository;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import com.example._1.entity.Loan;

public interface LoanRepository extends JpaRepository<Loan, Long> {
    List<Loan> findByReturnedFalse();
}


