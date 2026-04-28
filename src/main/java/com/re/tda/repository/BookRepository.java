package com.re.tda.repository;

import com.re.tda.model.Book;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.atomic.AtomicLong;

@Repository
public class BookRepository {
    private final List<Book> bookStorage = new ArrayList<>();
    private final AtomicLong idGenerator = new AtomicLong(1);

    public BookRepository() {
        save(new Book(null, "The Great Gatsby", "F. Scott Fitzgerald", "978-0743273565", 1925, 10.99));
        save(new Book(null, "Clean Code", "Robert C. Martin", "978-0132350884", 2008, 35.5));
        save(new Book(null, "The Pragmatic Programmer", "Andrew Hunt", "978-0201616224", 1999, 45.0));
        save(new Book(null, "Effective Java", "Joshua Bloch", "978-0134685991", 2018, 42.0));
        save(new Book(null, "Design Patterns", "Erich Gamma", "978-0201633610", 1994, 50.0));
        save(new Book(null, "Introduction to Algorithms", "Thomas H. Cormen", "978-0262033848", 2009, 85.0));
        save(new Book(null, "Refactoring", "Martin Fowler", "978-0134757599", 2018, 48.0));
        save(new Book(null, "To Kill a Mockingbird", "Harper Lee", "978-0061120084", 1960, 14.99));
        save(new Book(null, "1984", "George Orwell", "978-0451524935", 1949, 9.99));
        save(new Book(null, "The Hobbit", "J.R.R. Tolkien", "978-0547928227", 1937, 12.5));
    }

    public List<Book> findAllBooks() {
        return new ArrayList<>(bookStorage);
    }

    public Optional<Book> findById(Long id) {
        return bookStorage.stream().filter(book -> book.getId().equals(id)).findFirst();
    }

    public Book save(Book book) {
        if (book.getId() == null) {
            book.setId(idGenerator.getAndIncrement());
        }
        bookStorage.add(book);
        return book;
    }

    public Book update(Book book) {
        for (int i = 0; i < bookStorage.size(); i++) {
            if (bookStorage.get(i).getId().equals(book.getId())) {
                bookStorage.set(i, book);
                return book;
            }
        }
        return save(book);
    }

    public void delete(Long id) {
        bookStorage.removeIf(book -> book.getId().equals(id));
    }
}
