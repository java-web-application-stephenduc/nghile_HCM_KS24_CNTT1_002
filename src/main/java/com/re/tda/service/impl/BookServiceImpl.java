package com.re.tda.service.impl;

import com.re.tda.model.Book;
import com.re.tda.repository.BookRepository;
import com.re.tda.service.BookService;
import org.springframework.stereotype.Service;

import java.util.Comparator;
import java.util.List;
import java.util.Locale;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class BookServiceImpl implements BookService {
    private final BookRepository bookRepository;

    public BookServiceImpl(BookRepository bookRepository) {
        this.bookRepository = bookRepository;
    }

    @Override
    public List<Book> findAll(String keyword, String sortField, String sortDir) {
        String normalizedKeyword = keyword == null ? "" : keyword.trim().toLowerCase(Locale.ROOT);
        List<Book> filtered = bookRepository.findAllBooks().stream()
                .filter(book -> normalizedKeyword.isEmpty()
                        || book.getTitle().toLowerCase(Locale.ROOT).contains(normalizedKeyword)
                        || book.getAuthor().toLowerCase(Locale.ROOT).contains(normalizedKeyword))
                .collect(Collectors.toList());

        Comparator<Book> comparator = buildComparator(sortField);
        if ("desc".equalsIgnoreCase(sortDir)) {
            comparator = comparator.reversed();
        }
        filtered.sort(comparator);
        return filtered;
    }

    @Override
    public Optional<Book> findById(Long id) {
        return bookRepository.findById(id);
    }

    @Override
    public Book create(Book book) {
        return bookRepository.save(book);
    }

    @Override
    public Book update(Book book) {
        return bookRepository.update(book);
    }

    @Override
    public void delete(Long id) {
        bookRepository.delete(id);
    }

    private Comparator<Book> buildComparator(String sortField) {
        String field = sortField == null ? "title" : sortField.trim().toLowerCase(Locale.ROOT);
        return switch (field) {
            case "publicationyear" -> Comparator.comparing(Book::getPublicationYear, Comparator.nullsLast(Integer::compareTo));
            case "price" -> Comparator.comparing(Book::getPrice, Comparator.nullsLast(Double::compareTo));
            default -> Comparator.comparing(Book::getTitle, Comparator.nullsLast(String::compareToIgnoreCase));
        };
    }
}
