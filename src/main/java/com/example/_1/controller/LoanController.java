package com.example._1.controller;



	
	import org.springframework.stereotype.Controller;
	import org.springframework.ui.Model;
	import org.springframework.web.bind.annotation.*;

import com.example._1.service.LibraryService;

	@Controller
	@RequestMapping("/loans")
	public class LoanController {
	    private final LibraryService service;
	    public LoanController(LibraryService service) { this.service = service; }

	    @GetMapping
	    public String list(Model model) {
	        model.addAttribute("loans", service.getActiveLoans());
	        return "loan/list";
	    }

	    @GetMapping("/issue")
	    public String issueForm(Model model) {
	        model.addAttribute("books", service.getAllBooks());
	        model.addAttribute("members", service.getAllMembers());
	        return "loan/form";
	    }

	    @PostMapping("/issue")
	    public String issue(@RequestParam Long bookId, @RequestParam Long memberId, Model model) {
	        try {
	            service.issueLoan(bookId, memberId);
	            return "redirect:/loans";
	        } catch (Exception ex) {
	            model.addAttribute("error", ex.getMessage());
	            model.addAttribute("books", service.getAllBooks());
	            model.addAttribute("members", service.getAllMembers());
	            return "loan/form";
	        }
	    }

	    @PostMapping("/return/{id}")
	    public String returnLoan(@PathVariable Long id) {
	        service.returnLoan(id);
	        return "redirect:/loans";
	    }
	}


