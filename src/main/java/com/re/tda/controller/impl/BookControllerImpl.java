package com.re.tda.controller.impl;

import com.re.tda.controller.BookController;
import com.re.tda.model.Book;
import com.re.tda.service.BookService;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
@RequestMapping
public class BookControllerImpl implements BookController {
    private final BookService bookService;

    public BookControllerImpl(BookService bookService) {
        this.bookService = bookService;
    }

    @Override
    public String listBooks(@RequestParam(value = "keyword", required = false) String keyword,
                            @RequestParam(value = "sortField", required = false) String sortField,
                            @RequestParam(value = "sortDir", required = false) String sortDir,
                            Model model) {
        String resolvedSortField = sortField == null ? "title" : sortField;
        String resolvedSortDir = sortDir == null ? "asc" : sortDir;
        model.addAttribute("books", bookService.findAll(keyword, resolvedSortField, resolvedSortDir));
        model.addAttribute("keyword", keyword);
        model.addAttribute("sortField", resolvedSortField);
        model.addAttribute("sortDir", resolvedSortDir);
        model.addAttribute("reverseSortDir", "asc".equalsIgnoreCase(resolvedSortDir) ? "desc" : "asc");
        return "book-table";
    }

    @Override
    public String showCreateForm(Model model) {
        model.addAttribute("book", new Book());
        model.addAttribute("formTitle", "Add new book");
        model.addAttribute("formAction", "/books");
        return "book-from";
    }

    @Override
    public String createBook(@Valid @ModelAttribute("book") Book book, BindingResult bindingResult, Model model) {
        if (bindingResult.hasErrors()) {
            model.addAttribute("formTitle", "Add new book");
            model.addAttribute("formAction", "/books");
            return "book-from";
        }
        bookService.create(book);
        return "redirect:/books";
    }

    @Override
    public String showEditForm(@PathVariable("id") Long id, Model model) {
        return bookService.findById(id)
                .map(existing -> {
                    model.addAttribute("book", existing);
                    model.addAttribute("formTitle", "Update book");
                    model.addAttribute("formAction", "/books/" + id);
                    return "book-from";
                })
                .orElseGet(() -> "redirect:/books");
    }

    @Override
    public String updateBook(@PathVariable("id") Long id,
                             @Valid @ModelAttribute("book") Book book,
                             BindingResult bindingResult,
                             Model model) {
        if (bindingResult.hasErrors()) {
            model.addAttribute("formTitle", "Update book");
            model.addAttribute("formAction", "/books/" + id);
            return "book-from";
        }
        book.setId(id);
        bookService.update(book);
        return "redirect:/books";
    }

    @Override
    public String deleteBook(@PathVariable("id") Long id,
                             @RequestParam(value = "keyword", required = false) String keyword,
                             @RequestParam(value = "sortField", required = false) String sortField,
                             @RequestParam(value = "sortDir", required = false) String sortDir) {
        bookService.delete(id);
        String query = buildQueryString(keyword, sortField, sortDir);
        return "redirect:/books" + query;
    }

    private String buildQueryString(String keyword, String sortField, String sortDir) {
        StringBuilder builder = new StringBuilder();
        if (keyword != null && !keyword.isBlank()) {
            builder.append("?keyword=").append(keyword);
        }
        if (sortField != null && !sortField.isBlank()) {
            builder.append(builder.isEmpty() ? "?" : "&")
                    .append("sortField=").append(sortField);
        }
        if (sortDir != null && !sortDir.isBlank()) {
            builder.append(builder.isEmpty() ? "?" : "&")
                    .append("sortDir=").append(sortDir);
        }
        return builder.toString();
    }
}
