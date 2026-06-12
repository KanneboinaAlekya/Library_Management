package com.example._1.controller;
    import org.springframework.stereotype.Controller;
	import org.springframework.ui.Model;
	import org.springframework.web.bind.annotation.*;

import com.example._1.entity.Book;
import com.example._1.service.LibraryService;

	@Controller
	@RequestMapping("/books")
	public class BookController {

	    private final LibraryService service;
	    public BookController(LibraryService service) { this.service = service; }

	    @GetMapping
	    public String list(Model model) {
	        model.addAttribute("books", service.getAllBooks());
	        return "book/list";
	    }

	    @GetMapping("/new")
	    public String newForm(Model model) {
	        model.addAttribute("book", new Book());
	        return "book/form";
	    }

	    @PostMapping
	    public String create(Book book) {
	        service.saveBook(book);
	        return "redirect:/books";
	    }
	}


