package uy.KatzeTrinktMate.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.math.BigDecimal;

import javax.sound.midi.InvalidMidiDataException;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Order;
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

    @Test
    @Order(3)
    void addValidBookAssignsIdAndKeepsTitle() {
        Book bookTest = service
                .addBook(new Book(null, "1212321", "Fubol", "Pepe Mesi", 1281, 6, new BigDecimal("1000")));
        assertEquals(service.listBooks().get(0), service.findById(bookTest.getId()), "The first book id should be 1");
        assertEquals("Fubol", service.findById(bookTest.getId()).getTitle(), "The title of book was not found");

    }

    @Test
    @Order(2)
    void addBookWithDuplicateISBNThrows() {
        Book book1 = service.addBook(
                new Book(30L, "978-0-306-40615-7", "Caperusita Roja", "Gwyn", 1899, 40, new BigDecimal("300")));
        Book book2 = new Book(31L, "978-0-306-40615-7", "Gata magica", "Nose", 2009, 4, new BigDecimal("492"));
        DuplicateIsbnException isbnException = assertThrows(DuplicateIsbnException.class, () -> {
            service.addBook(book2);
        });
        assertTrue(isbnException.getMessage().equalsIgnoreCase(book1.getIsbn().trim()));
    }

    @Test
    @Order(1)
    void addBookWithEmptyTitleThrow() {
        Book bookTest = new Book(36L, "978-0-306-40615-2", "", "Gwyn", 1899, 40, new BigDecimal("3003"));
        InvalidBookException res = assertThrows(
                InvalidBookException.class,
                () -> service
                        .addBook(bookTest));
        assertEquals("Title of Book cannot be empty", res.getMessage());
    }
}