package uy.KatzeTrinktMate.service;

import uy.KatzeTrinktMate.exception.BookNotFoundException;
import uy.KatzeTrinktMate.exception.DuplicateIsbnException;
import uy.KatzeTrinktMate.exception.InvalidBookException;
import uy.KatzeTrinktMate.model.Book;
import uy.KatzeTrinktMate.repository.BookRepository;
import uy.KatzeTrinktMate.util.InputValidation;

import java.util.List;
import java.util.Optional;

public class BookService {
    private final BookRepository bookRepo;

    public BookService(BookRepository bookRepository) {
        this.bookRepo = bookRepository;
    }

    // Validate book fields and throw an exception if any fails
    // Remember: The String save with .trim()
    private void validateBook(Book book) {
        if (book == null)
            throw new InvalidBookException("No information has been entered");
        
        if (InputValidation.emptyText(book.getTitle()) || book.getTitle().isBlank())
            throw new InvalidBookException("Title of Book cannot be empty");
        
        if (InputValidation.emptyText(book.getAuthor()) || book.getAuthor().isBlank())
            throw new InvalidBookException("Author of Book cannot be empty");
        
        if (InputValidation.emptyText(book.getIsbn()) || book.getIsbn().isBlank())
            throw new InvalidBookException("ISBN of Book cannot be empty");
        
        if (InputValidation.priceNegative(book.getPrice()))
            throw new InvalidBookException("The price can't be negative");
        
        if (InputValidation.numNegative(book.getStock()))
            throw new InvalidBookException("The stock can't be negative");
        
        checkIsbnIsUnique(book.getIsbn().trim());

    }

    // Return the Book or throw BookNotFoundException
    public Book findById(Long id) {
        Optional<Book> searchBook = bookRepo.bookForId(id);
        return searchBook.orElseThrow(() -> new BookNotFoundException("Book with id: " + id + " wasn't found"));
    }

    public void checkIsbnIsUnique(String isbn) {
        Optional<Book> takeIsbn = bookRepo.bookForISBN(isbn);
        if (takeIsbn.isPresent())
            throw new DuplicateIsbnException("The book with isbn: " + isbn + " already exists");
    }

    public Book addBook(Book bookData) {
        validateBook(bookData);
        return bookRepo.addBook(bookData);
    }

    // Validate that the book exists using findById() before delete it
    public void deleteBook(Long id) {
        findById(id);
        bookRepo.deleteBook(id);
    }

    // Retrieve a list of all saved books
    public List<Book> listBooks() {
        return bookRepo.showBooks();
    }

}
