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
    private final InputValidation inputVal;

    public BookService(BookRepository bookRepository, InputValidation inputVal) {
        this.bookRepo = bookRepository;
        this.inputVal = inputVal;
    }

    // Validate book fields and throw an exception if any fails
    private void validateBook(Book book) {
        if (book == null)
            throw new InvalidBookException("The Book can't be null");
        if (inputVal.emptyText(book.getTitle()) || inputVal.emptyText(book.getIsbn())
                || inputVal.emptyText(book.getAuthor()))
            throw new InvalidBookException("Some fields are empty");
        if (inputVal.priceNegative(book.getPrice()))
            throw new InvalidBookException("The price can't be negative");
        if (InputValidation.numNegative(book.getStock()))
            throw new InvalidBookException("The stock can't be negative");
    }

    // Find a book ID to check if it already exists
    public Book findById(Long id) {
        Optional<Book> searchBook = bookRepo.bookForId(id);
        return searchBook.orElseThrow(() -> new BookNotFoundException("Book with id: " + id + " wasn't found"));
    }   

    public void checkIsbnIsUnique(String isbn) {
        Optional<Book> takeIsbn = bookRepo.bookForISBN(isbn);
        if (takeIsbn.isPresent()) 
            throw new DuplicateIsbnException("The book with isbn: "+ isbn + " already exist");
    }

    public Book addBook(Book bookData){
        if (bookData == null) 
            throw new InvalidBookException("No information has benn entered");
        if (bookData.getIsbn() == null || bookData.getIsbn() == "")
            throw new InvalidBookException("Input an ISBN to add book");

        validateBook(bookData);
        checkIsbnIsUnique(bookData.getIsbn().trim());
        bookRepo.addBook(bookData);
        return bookData;
    }

    // Validate that the book exists using findById() before delete it
    public void deleteBook(Long id) {
        findById(id);
        bookRepo.deleteBook(id);
    }

    // Restrieve a list of all saved books
    public List<Book> listBooks() {
        return bookRepo.showBooks();
    }

}
