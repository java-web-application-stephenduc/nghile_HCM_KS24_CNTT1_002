package com.re.tda.controller;

import com.re.tda.model.Book;
import jakarta.validation.Valid;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

public interface BookController {
	@GetMapping("/books")
	String listBooks(
			@RequestParam(value = "keyword", required = false) String keyword,
			@RequestParam(value = "sortField", required = false) String sortField,
			@RequestParam(value = "sortDir", required = false) String sortDir,
			Model model);

	@GetMapping("/books/new")
	String showCreateForm(Model model);

	@PostMapping("/books")
	String createBook(@Valid @ModelAttribute("book") Book book, BindingResult bindingResult, Model model);

	@GetMapping("/books/{id}/edit")
	String showEditForm(@PathVariable("id") Long id, Model model);

	@PostMapping("/books/{id}")
	String updateBook(@PathVariable("id") Long id,
					  @Valid @ModelAttribute("book") Book book,
					  BindingResult bindingResult,
					  Model model);

	@PostMapping("/books/{id}/delete")
	String deleteBook(@PathVariable("id") Long id,
					  @RequestParam(value = "keyword", required = false) String keyword,
					  @RequestParam(value = "sortField", required = false) String sortField,
					  @RequestParam(value = "sortDir", required = false) String sortDir);
}
