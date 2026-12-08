package uy.KatzeTrinktMate.repository;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Optional;

import uy.KatzeTrinktMate.exception.InvalidBookException;
import uy.KatzeTrinktMate.model.Book;
import uy.KatzeTrinktMate.util.InputValidation;

public class MemorySaveBook implements BookRepository {
    private final Map<Long, Book> bookStorage = new HashMap<>();
    private Long nextId = 1L;

    @Override
    public Book addBook(Book newBook) {
        if (newBook == null)
            throw new NullPointerException("Book can't be null");
        
        Long id = nextId++;
        newBook.setId(id);
        bookStorage.put(id, newBook);
        return newBook;
    }

    @Override
    public Book editBook(Long id, Book editBook) {
        if (InputValidation.numNegative(id))
            throw new IllegalArgumentException("Invalid book ID");
        if (editBook == null)
            throw new InvalidBookException("Book data can't be null");

        Book oldBook = bookStorage.get(id);
        if (oldBook == null)
            throw new NoSuchElementException("The Book with id:" + id + " does not exist");

        // We confirm that the id used is for the edited book
        editBook.setId(id);
        bookStorage.replace(id, editBook);
        return editBook;
    }

    @Override
    public List<Book> showBooks() {
        return new ArrayList<>(bookStorage.values()); //:3
    }

    @Override
    public List<Book> bookForAuthor(String author) {
        List<Book> authors = new ArrayList<>();
        if (InputValidation.emptyText(author))
            throw new IllegalArgumentException("Search author of book can't be empty");
        for (Book temBook : bookStorage.values()) {
            if (temBook.getAuthor().trim().toLowerCase().contains(author.trim().toLowerCase()))
                authors.add(temBook);
        }
        return authors;
    }

    // here, check if a book alredy exist (not how many much there are)
    @Override
    public Optional<Book> bookForISBN(String isbn) {
        for (Book searchBook : bookStorage.values()) {
            if (searchBook.getIsbn().trim().equalsIgnoreCase(isbn.trim()))
                return Optional.of(searchBook);
        }
        return Optional.empty();
    }

    // this method is for use other methods
    @Override
    public Optional<Book> bookForId(Long id) {
        return Optional.ofNullable(bookStorage.get(id));
    }

    @Override
    public List<Book> bookForTitle(String title) {
        List<Book> titleBooks = new ArrayList<>();
        if (InputValidation.emptyText(title))
            throw new IllegalArgumentException("Search text of book can't be empty");
        for (Book tempBook : bookStorage.values()) {
            if (tempBook.getTitle().trim().toLowerCase().contains(title.trim().toLowerCase()))
                titleBooks.add(tempBook);
        }
        return titleBooks;
    }

    @Override
    public void deleteBook(Long id) {
        if (InputValidation.numNegative(id))
            throw new IllegalArgumentException("Book invalid");
        Book delBook = bookStorage.get(id);
        if (delBook == null)
            throw new NoSuchElementException("Book wasn't found");

        bookStorage.remove(id, delBook);
    }

}
