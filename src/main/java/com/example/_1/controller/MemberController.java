package com.example._1.controller;


	import org.springframework.stereotype.Controller;
	import org.springframework.ui.Model;
	import org.springframework.web.bind.annotation.*;

import com.example._1.entity.Member;
import com.example._1.service.LibraryService;

	@Controller
	@RequestMapping("/members")
	public class MemberController {
	    private final LibraryService service;
	    public MemberController(LibraryService service) { this.service = service; }

	    @GetMapping
	    public String list(Model model) {
	        model.addAttribute("members", service.getAllMembers());
	        return "member/list";
	    }

	    @GetMapping("/new")
	    public String newForm(Model model) {
	        model.addAttribute("member", new Member());
	        return "member/form";
	    }

	    @PostMapping
	    public String create(Member member) {
	        service.saveMember(member);
	        return "redirect:/members";
	    }
	}



