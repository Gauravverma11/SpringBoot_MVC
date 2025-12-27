package com.company.library.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

import com.company.library.entity.book;
import com.company.library.service.BookService;

import jakarta.servlet.http.HttpSession;

@Controller
public class bookController {
	
	@Autowired
	private BookService service;
	
	@GetMapping("/addBook")
	public String addBookPage(HttpSession session) {
		if(session.getAttribute("u") == null)
			return "login";
		return "addBook";
	}
	
	@PostMapping("/addBook")
	public String addBook(book b) {
		service.save(b);
		return "redirect:/viewBooks";
	}
	
	@GetMapping("/viewBooks")
	public String viewBooks(Model m) {
		m.addAttribute("books", service.getAll());
		return "viewBooks";
	}
	  // DELETE BOOK
    @GetMapping("/deleteBook/{id}")
    public String deleteBook(@PathVariable int id) {
        service.delete(id);
        return "redirect:/viewBooks";
    }

    // SHOW UPDATE FORM
    @GetMapping("/editBook/{id}")
    public String editBook(@PathVariable int id, Model model) {
        model.addAttribute("book", service.getById(id));
        return "updateBook";
    }

    // UPDATE BOOK
    @PostMapping("/updateBook")
    public String updateBook(book b) {
        service.save(b);
        return "redirect:/viewBooks";
    }
	
	
}
