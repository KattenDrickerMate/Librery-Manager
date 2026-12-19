package uy.KatzeTrinktMate.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.math.BigDecimal;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import uy.KatzeTrinktMate.exception.BookNotFoundException;
import uy.KatzeTrinktMate.exception.DuplicateIsbnException;
import uy.KatzeTrinktMate.exception.InvalidBookException;
import uy.KatzeTrinktMate.model.Book;
import uy.KatzeTrinktMate.repository.MemorySaveBook;

/**
 * BookServiceTest
 */
public class BookServiceTest {

    private BookService service;

    @BeforeEach
    void setUp() {
        service = new BookService(new MemorySaveBook());
    }

    // Test for the valid addBook method
    @Test
    @DisplayName("Take a book and valid if the id is 1 and listBook size was 1 too")
    void addValidBookAssignsId() {
       Book bookTest = service
                .addBook(new Book(null, "1212321", "Fubol", "Pepe Mesi", 1281, 6, new BigDecimal("1000")));
        assertEquals(1L, service.findById(bookTest.getId()).getId());
        assertTrue(service.listBooks().size() == 1);

    }

    @Test
    @DisplayName("Add two books and compare if ISBN there are not same. If same throw DuplicateIsbnException")
    void addBookWithDuplicateISBNThrows() {
        service.addBook(new Book(30L, "978-0-306-40615-7", "Caperusita Roja", "Gwyn", 1899, 40, new BigDecimal("300")));
        Book book2 = new Book(31L, "978-0-306-40615-7", "Gata magica", "Nose", 2009, 4, new BigDecimal("492"));

        DuplicateIsbnException isbnException = assertThrows(DuplicateIsbnException.class, () -> {
            service.addBook(book2);
        });
        assertEquals("The book with isbn: " + book2.getIsbn() + " already exists", isbnException.getMessage());
    }

    @Test
    @DisplayName("To add book validate if title is not empty or null")
    void addBookWithEmptyTitleThrow() {
        Book bookTest = new Book(36L, "978-0-306-40615-2", "", "Gwyn", 1899, 40, new BigDecimal("3003"));
        InvalidBookException res = assertThrows(
                InvalidBookException.class,
                () -> service
                        .addBook(bookTest));
        assertEquals("Title of Book cannot be empty", res.getMessage());
    }

    // Test for the valid findByID method
    @Test
    void findBookByIdReturnBook() {
        Book bookFind = service.addBook(
                new Book(1L, "978-0-306-40615-2", "Empanada con ARROZ", "Gwyn", 1899, 40, new BigDecimal("3003")));
        assertEquals(service.listBooks().get(0), service.findById(bookFind.getId()));
    }

    @Test
    @DisplayName("find book with non exist id and if not found throw BookNotFoundException")
    void findBookByIdWithUnknowsThorws() {
        Long nonExistedntId = 8993L;    
        BookNotFoundException res = assertThrows(BookNotFoundException.class, () -> service.findById(nonExistedntId));
        assertEquals("Book with id: " + nonExistedntId + " wasn't found", res.getMessage());
    }


    // Test for the valid deleteBook method
    //Method 1:check the book to delete alredy exist

    //Method 2:Validate if the book and its data exist

}