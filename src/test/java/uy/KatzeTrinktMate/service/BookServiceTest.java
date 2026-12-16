package uy.KatzeTrinktMate.service;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.math.BigDecimal;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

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
    void ifUserWasAdded() {
        Book bookTest = service
                .addBook(new Book(null, "1212321", "Fubol", "Pepe Mesi", 1281, 6, new BigDecimal("1000")));
        assertEquals(1L,
                bookTest.getId(), "The book is not found");
        assertEquals("Fubol",
                bookTest.getTitle(), "The book not have same title");
    }

}