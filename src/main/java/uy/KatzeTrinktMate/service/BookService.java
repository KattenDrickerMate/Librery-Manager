package uy.KatzeTrinktMate.service;

import uy.KatzeTrinktMate.exception.BookNotFoundException;
import uy.KatzeTrinktMate.model.Book;
import uy.KatzeTrinktMate.repository.BookRepository;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

public class BookService {
    private final BookRepository bookRepo;
    public BookService(BookRepository bookRepository) {
        this.bookRepo = bookRepository;
    }

    public List<Book> listBooks() {
        return bookRepo.showBooks();
    }

    public Book findById(Long id) {
        Optional<Book> searchBook = bookRepo.bookForId(id);
        return searchBook.orElseThrow(() -> new BookNotFoundException("Book with id: "+ id +" wasn't found"));
        
    }

    public void delBook(Long id) {
        if (findById(id) == null)
            throw new BookNotFoundException("Book with id: "+ id +" wasn't found");
        bookRepo.deleteBook(id);
    }

    // Compare if the price of book is negative
    public boolean priceNegative(BigDecimal p) {
        return p == null || p.compareTo(BigDecimal.ZERO) < 0;
    }

}
// comment for me future: here i'll code validation for check if isbn is
// duplicate
// check if there are many duplicate books
// for (Book existBook : bookStorage.values()) {
// if (existBook.getIsbn().trim().equalsIgnoreCase(newBook.getIsbn().trim())) {
// throw new IllegalArgumentException("The book already exists");
// }
// }
