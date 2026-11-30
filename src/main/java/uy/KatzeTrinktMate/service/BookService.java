package uy.KatzeTrinktMate.service;

import uy.KatzeTrinktMate.exception.BookNotFoundException;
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

    private void validateFails (Book book){
        if (book == null) 
            throw new InvalidBookException("The Book can't be null");
        if (inputVal.emptyText(book.getTitle()) || inputVal.emptyText(book.getIsbn()) || inputVal.emptyText(book.getAuthor())) 
            throw new InvalidBookException("Some fields are empty");
        if (inputVal.priceNegative(book.getPrice())) 
            throw new InvalidBookException("The price can't be negative");
        if (InputValidation.numNegative(book.getStock())) 
            throw new InvalidBookException("The stock can't be negative");
            
    }
    


    public List<Book> listBooks() {
        return bookRepo.showBooks();
    }

    // public Book isbnDuplicate(){
        
    // }

    public Book findById(Long id) {
        Optional<Book> searchBook = bookRepo.bookForId(id);
        return searchBook.orElseThrow(() -> new BookNotFoundException("Book with id: "+ id +" wasn't found"));
        
    }

    public void deleteBook(Long id) {
        findById(id);
        bookRepo.deleteBook(id);
    }

    

}
