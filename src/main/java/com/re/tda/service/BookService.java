package com.re.tda.service;

import com.re.tda.model.Book;

import java.util.List;
import java.util.Optional;

public interface BookService {
	List<Book> findAll(String keyword, String sortField, String sortDir);

	Optional<Book> findById(Long id);

	Book create(Book book);

	Book update(Book book);

	void delete(Long id);
}
