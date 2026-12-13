package uy.KatzeTrinktMate.service;

import uy.KatzeTrinktMate.exception.BookNotFoundException;
import uy.KatzeTrinktMate.exception.DuplicateIsbnException;
import uy.KatzeTrinktMate.exception.InvalidBookException;
import uy.KatzeTrinktMate.model.Book;
import uy.KatzeTrinktMate.repository.BookRepository;
import uy.KatzeTrinktMate.util.InputValidation;

import java.util.LinkedHashSet;
import java.util.List;
import java.util.Optional;
import java.util.Set;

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

        if (InputValidation.emptyText(book.getTitle()))
            throw new InvalidBookException("Title of Book cannot be empty");

        if (InputValidation.emptyText(book.getAuthor()))
            throw new InvalidBookException("Author of Book cannot be empty");

        if (InputValidation.emptyText(book.getIsbn()))
            throw new InvalidBookException("ISBN of Book cannot be empty");

        if (InputValidation.priceNegative(book.getPrice()))
            throw new InvalidBookException("The price can't be negative");

        if (InputValidation.numNegative(book.getStock()))
            throw new InvalidBookException("The stock can't be negative");
    }

    // Return the Book or throw BookNotFoundException
    public Book findById(Long id) {
        Optional<Book> searchBook = bookRepo.bookForId(id);
        return searchBook.orElseThrow(() -> new BookNotFoundException("Book with id: " + id + " wasn't found"));
    }

    private void checkIsbnIsUnique(String isbn) {
        Optional<Book> takeIsbn = bookRepo.bookForISBN(isbn);
        if (takeIsbn.isPresent())
            throw new DuplicateIsbnException("The book with isbn: " + isbn + " already exists");
    }

    public Book addBook(Book bookData) {
        validateBook(bookData);
        checkIsbnIsUnique(bookData.getIsbn().trim());
        return bookRepo.addBook(bookData);
    }

    public Book editBook(Long id, Book newBook) {
        validateBook(newBook);
        Book oldBook = findById(id);
        if (!oldBook.getIsbn().trim().equalsIgnoreCase(newBook.getIsbn().trim()))
            checkIsbnIsUnique(newBook.getIsbn().trim());
        return bookRepo.editBook(id, newBook);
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

    public Set<Book> searchOfBooks(String text) {
        Set<Book> resultToSearch = new LinkedHashSet<>();

        if (InputValidation.emptyText(text))
            return resultToSearch;

        List<Book> bookByAuthors = bookRepo.bookForAuthor(text);
        List<Book> bookByTitles = bookRepo.bookForTitle(text);

        resultToSearch.addAll(bookByAuthors);
        resultToSearch.addAll(bookByTitles);
        return resultToSearch;
    }

    // the value stock depends of menu(User choice the amount), if you choice reduce
    // or add books
    public Book adjustStock(Long id, int quantity) {
        Book bookStock = findById(id);
        if (quantity == 0) {
            return bookStock;
        }
        int oldStock = bookStock.getStock();
        int totalStock = oldStock + quantity;
        if (InputValidation.numNegative(totalStock)) {
            throw new InvalidBookException("Not enough stock: available " + oldStock + ", requested: "
                    + Math.abs(quantity) + " (" + (Math.abs(quantity) - oldStock) + " missing). ");
        }
        bookStock.setStock(totalStock);
        return bookRepo.editBook(id, bookStock);
    }
}
