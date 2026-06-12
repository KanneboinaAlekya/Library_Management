package com.example._1.service;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.example._1.entity.Book;
import com.example._1.entity.Loan;
import com.example._1.entity.Member;
import com.example._1.repository.BookRepository;
import com.example._1.repository.LoanRepository;
import com.example._1.repository.MemberRepository;

import jakarta.transaction.Transactional;

@Service
	public class LibraryService {

	    private final BookRepository bookRepo;
	    private final MemberRepository memberRepo;
	    private final LoanRepository loanRepo;

	    public LibraryService(BookRepository bookRepo, MemberRepository memberRepo, LoanRepository loanRepo) {
	        this.bookRepo = bookRepo;
	        this.memberRepo = memberRepo; 
	        this.loanRepo = loanRepo;
	    }

	    // Books
	    public List<Book> getAllBooks()
	    { 
	    	return bookRepo.findAll(); 
	    }
	    public Book saveBook(Book book)
	    {
	    	return bookRepo.save(book); 
	    	}
	    public Optional<Book> getBook(Long id) {
	    	return bookRepo.findById(id); 
	    	}

	    // Members
	    public List<Member> getAllMembers() { return memberRepo.findAll(); }
	    public Member saveMember(Member m) { return memberRepo.save(m); }
	    public Optional<Member> getMember(Long id) { return memberRepo.findById(id); }

	    // Loans
	    public List<Loan> getActiveLoans() { return loanRepo.findByReturnedFalse(); }
	    @Transactional
	    public Loan issueLoan(Long bookId, Long memberId) {
	        Book book = bookRepo.findById(bookId).orElseThrow();
	        Member member = memberRepo.findById(memberId).orElseThrow();
	        if (!book.isAvailable()) throw new IllegalStateException("Book not available");
	        book.setAvailable(false);
	        Book saved = bookRepo.save(book);
	        Loan loan = new Loan(saved, member, LocalDate.now());
	        return loanRepo.save(loan);
	    }
	    @Transactional
	    public Loan returnLoan(Long loanId) {
	        Loan loan = loanRepo.findById(loanId).orElseThrow();
	        if (loan.isReturned()) return loan;
	        loan.setReturned(true);
	        loan.setReturnDate(LocalDate.now());
	        Book book = loan.getBook();
	        book.setAvailable(true);
	        bookRepo.save(book);
	        return loanRepo.save(loan);
	    }
	}



