package com.example.bookmanagement.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import com.example.bookmanagement.entity.Book;
import com.example.bookmanagement.service.BookService;

@Controller
public class WebController {

	private final BookService service;

	public WebController(BookService service) {
		this.service = service;
	}

	@GetMapping("/")
	public String root() {
		return "redirect:/web/books";
	}

	@GetMapping("/login")
	public String loginPage() {
		return "login";
	}

	@GetMapping("/web/books")
	public String getAllBooks(Model model) {
		model.addAttribute("books", service.getAllBook());
		return "books";
	}

	@GetMapping("/web/books/add")
	public String showAddForm(Model model) {
		model.addAttribute("book", new Book());
		return "add-book";
	}

	@PostMapping("/web/books/save")
	public String saveBook(@ModelAttribute Book book, Model model) {
		try {
			service.saveBook(book);
		} catch (RuntimeException e) {
			model.addAttribute("error", e.getMessage());
			model.addAttribute("book", book);
			return "add-book";
		}
		return "redirect:/web/books";
	}

	@GetMapping("/web/books/edit/{id}")
	public String showEditForm(@PathVariable Integer id, Model model) {
		model.addAttribute("book", service.getBookById(id));
		return "edit-book";
	}

	@PostMapping("/web/books/update/{id}")
	public String updateBook(@PathVariable Integer id, @ModelAttribute Book book, Model model) {
		try {
			service.updateBook(id, book);
		} catch (RuntimeException e) {
			model.addAttribute("error", e.getMessage());
			model.addAttribute("book", book);
			return "edit-book";
		}
		return "redirect:/web/books";
	}

	@GetMapping("/web/books/delete/{id}")
	public String deleteBook(@PathVariable Integer id) {
		service.deleteBook(id);
		return "redirect:/web/books";
	}
}