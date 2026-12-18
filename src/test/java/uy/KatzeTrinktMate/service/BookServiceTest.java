package uy.KatzeTrinktMate.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.math.BigDecimal;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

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

    //Test for the valid addBook method
    @Test
    void addValidBookAssignsIdAndKeepsTitle() {
        Book bookTest = service
                .addBook(new Book(null, "1212321", "Fubol", "Pepe Mesi", 1281, 6, new BigDecimal("1000")));
        assertEquals(service.listBooks().get(0).getId(), service.findById(bookTest.getId()).getId(), "The first book id should be 1");
        assertEquals("Fubol", service.findById(bookTest.getId()).getTitle(), "The title of book was not found");
    }

    @Test
    void addBookWithDuplicateISBNThrows() {
        Book book1 = service.addBook(
                new Book(30L, "978-0-306-40615-7", "Caperusita Roja", "Gwyn", 1899, 40, new BigDecimal("300")));
        Book book2 = new Book(31L, "978-0-306-40615-7", "Gata magica", "Nose", 2009, 4, new BigDecimal("492"));

        DuplicateIsbnException isbnException = assertThrows(DuplicateIsbnException.class, () -> {
            service.addBook(book2);
        });
        assertEquals("The book with isbn: " + book2.getIsbn()+ " already exists", isbnException.getMessage());
    }

    @Test
    void addBookWithEmptyTitleThrow() {
        Book bookTest = new Book(36L, "978-0-306-40615-2", "", "Gwyn", 1899, 40, new BigDecimal("3003"));
        InvalidBookException res = assertThrows(
                InvalidBookException.class,
                () -> service
                        .addBook(bookTest));
        assertEquals("Title of Book cannot be empty", res.getMessage());
    }

    //Test for the valid findByID method
    @Test
    void getBookWithByID(){
        service.addBook(new Book(1L, "978-0-306-40615-2", "Empanada con ARROZ", "Gwyn", 1899, 40, new BigDecimal("3003")));
        Book bookFind = service.findById(1L);
        assertNotNull(bookFind);
    }
    @Test
    void getNotExistBookWithByID(){
        service.addBook(new Book(1L, "978-0-306-40615-2", "Empanada con ARROZ", "Gwyn", 1899, 40, new BigDecimal("3003")));
        Book bookFind = service.findById(1L);
        assertNull(bookFind);
    }
}