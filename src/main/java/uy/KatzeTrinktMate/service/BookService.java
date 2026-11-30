package uy.KatzeTrinktMate.service;

import uy.KatzeTrinktMate.exception.BookNotFoundException;
import uy.KatzeTrinktMate.model.Book;
import uy.KatzeTrinktMate.repository.BookRepository;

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

    public void deleteBook(Long id) {
        findById(id);
        bookRepo.deleteBook(id);
    }

    

}
