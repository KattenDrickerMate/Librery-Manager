package uy.KatzeTrinktMate.service;
import uy.KatzeTrinktMate.repository.BookRepository;

import java.math.BigDecimal;

public class BookService {
    private final BookRepository bookRepository;

    public BookService (BookRepository bookRepository){
        this.bookRepository = bookRepository;
    }
    
    public void listBooks(){
        System.out.println();
    }
   

        

    //Compare if the price of book is negative
    public boolean priceNegative(BigDecimal p){
       return p == null || p.compareTo(BigDecimal.ZERO) < 0;
    }


}
 //comment for me future: here i'll code validation for check if isbn is duplicate
    //check if there are many duplicate books
        // for (Book existBook : bookStorage.values()) {
        //     if (existBook.getIsbn().trim().equalsIgnoreCase(newBook.getIsbn().trim())) {
        //         throw new IllegalArgumentException("The book already exists");
        //     }
        // } 