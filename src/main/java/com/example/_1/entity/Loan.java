package com.example._1.entity;



	import jakarta.persistence.*;
	import java.time.LocalDate;

	@Entity
	public class Loan {
	    @Id
	    @GeneratedValue(strategy = GenerationType.IDENTITY)
	    private Long id;

	    @ManyToOne(optional = false) private Book book;
	    @ManyToOne(optional = false) private Member member;

	    private LocalDate loanDate;
	    private LocalDate returnDate;
	    private boolean returned = false;
         
	    public Loan() {}
	    public Loan(Book book, Member member, LocalDate loanDate) {
	        this.book = book; this.member = member; this.loanDate = loanDate;
	    }
        
	    // getters and setters
	    public Long getId() { return id; }
	    public void setId(Long id) { this.id = id; }
	    public Book getBook() { return book; }
	    public void setBook(Book book) { this.book = book; }
	    public Member getMember() { return member; }
	    public void setMember(Member member) { this.member = member; }
	    public LocalDate getLoanDate() { return loanDate; }
	    public void setLoanDate(LocalDate loanDate) { this.loanDate = loanDate; }
	    public LocalDate getReturnDate() { return returnDate; }
	    public void setReturnDate(LocalDate returnDate) { this.returnDate = returnDate; }
	    public boolean isReturned() { return returned; }
	    public void setReturned(boolean returned) { this.returned = returned; }
	}



