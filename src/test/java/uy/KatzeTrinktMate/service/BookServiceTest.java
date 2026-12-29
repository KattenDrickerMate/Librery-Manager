package uy.KatzeTrinktMate.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;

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

    // There create a book, but just we need to add a isbn
    private Book exampleBook(String isbn) {
        return new Book(null, isbn, "example", "L", 1829, 3, new BigDecimal("700"));
    }

    // Test for the valid addBook method
    @Test
    @DisplayName("Take a book and valid if the id is 1 and listBook size was 1 too")
    void addValidBookAssignsId() {
        Book bookTest = service
                .addBook(new Book(null, "1212321", "Fubol", "Pepe Mesi", 1281, 6, new BigDecimal("1000")));
        assertEquals(1L, service.findById(bookTest.getId()).getId());
        assertEquals(1, service.listBooks().size());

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
    @DisplayName("find a book and compare to title")
    void findBookByIdReturnBook() {
        Book bookFind = service.addBook(
                new Book(1L, "978-0-306-40615-2", "Empanada con ARROZ", "Gwyn", 1899, 40, new BigDecimal("3003")));
        assertEquals("Empanada con ARROZ", service.findById(bookFind.getId()).getTitle(), "The book alredy not exist");
    }

    @Test
    @DisplayName("find book with non exist id and if not found throw BookNotFoundException")
    void findBookByIdWithUnknowsThrows() {
        Long nonExistedntId = 8993L;
        BookNotFoundException res = assertThrows(BookNotFoundException.class, () -> service.findById(nonExistedntId));
        assertEquals("Book with id: " + nonExistedntId + " wasn't found", res.getMessage());
    }

    // Test for the valid deleteBook method

    @Test
    @DisplayName("If the book exist, compare to size of database and then delete book")
    void IfBookFoundThenDeleteBook() {
        Book bookToDelete = service.addBook(exampleBook("978-0-306-40615-2"));

        assertEquals(1, service.listBooks().size());

        service.deleteBook(bookToDelete.getId());

        assertEquals(0, service.listBooks().size());

    }

    @Test
    @DisplayName("search book to delete with by id. Then if the book not exist throw BookNotFoundException")
    void ifBookToDeleteUnknowsSoThrows() {
        Long nonBookId = 23L;
        BookNotFoundException res = assertThrows(BookNotFoundException.class, () -> service.deleteBook(nonBookId));
        assertEquals("Book with id: " + nonBookId + " wasn't found", res.getMessage());
    }

    // Test for the valid listBook methods
    @Test
    @DisplayName("Add two books on data base and check to if listBooks contains the isbns")
    void addTwoBooksAndReturnAList() {
        Book bookOne = service.addBook(exampleBook("23212jfds"));
        Book bookTwo = service.addBook(exampleBook("2fsk23554s"));

        assertEquals(2, service.listBooks().size());
        assertTrue(service.listBooks().contains(bookOne));
        assertTrue(service.listBooks().contains(bookTwo));

    }

    // Test for the valid adjustBook methods
    @Test
    @DisplayName("If there are 3 books in stock and add 5, the new stock will be 8")
    void addFiveStockInABookWithThreeToWillBeEight() {
        Book book1 = service.addBook(exampleBook("jinfsdafiln"));
        service.adjustStock(book1.getId(), 5);
        assertEquals(8, service.findById(book1.getId()).getStock());
    }

    @Test
    @DisplayName("There is 3 books in stock and reduce 5, if is negative throw InvalidBookException")
    void ifDropFiveBookInStockWithThreeCurrentThrow() {
        Book book1 = service.addBook(exampleBook("jinfsdafiln"));
        InvalidBookException resStock = assertThrows(InvalidBookException.class,
                () -> service.adjustStock(book1.getId(), -5));
        assertEquals("Not enough stock: available 3, requested: 5 (2 missing). ", resStock.getMessage());
    }

    // Test for the valid editBook methods
    @Test
    @DisplayName("Create book and edit its title and check if the title edited is same that wirted")
    void changesBookAndCheckIfTitleBookIsChanged() {
        Book bookTestEdit = service
                .addBook(new Book(null, "12392183dsa", "Test Title", "IDK", 2009, 128, new BigDecimal("8000")));

        Book bookNewEdited = service.editBook(bookTestEdit.getId(),
                new Book(null, "12392183dsa", "Libro pueba definitiva :D", "IDK", 2009, 128, new BigDecimal("8000")));
        assertEquals("Libro pueba definitiva :D", service.findById(bookNewEdited.getId()).getTitle());
    }

    @Test
    @DisplayName("Add two book to DB, Then edit a book with exist first ISBN, if alredy exist throw DuplicateIsbnException")
    void addTwoBooksAndEditOneWithIsbnOfFirstBooktoThrow() {
        // Add books at DB
        Book bookTestOne = service
                .addBook(exampleBook("12392183dsa"));
        Book bookTestTwo = service
                .addBook(exampleBook("jflsafqfn239"));

        // Edit second book with the isbn of first book
        Book editBookDuplicate = exampleBook("12392183dsa");
        DuplicateIsbnException res = assertThrows(DuplicateIsbnException.class,
                () -> service.editBook(bookTestTwo.getId(), editBookDuplicate));

        assertEquals("The book with isbn: " + bookTestOne.getIsbn() + " already exists", res.getMessage());

    }

    // Test for the valid searchOfBooks methods
    @Test
    @DisplayName("Add to DB a two books, then use searchOfBooks wirting a part of a title of a book must be appear one book with its name")
    void searchPartOfTitlesBookAndAppear() {
        service.addBook(new Book(null, "12392183dsa", "Principito", "IDK", 2009, 128, new BigDecimal("8000")));
        service.addBook(new Book(null, "k1el1fllkad", "Test Title", "IDK", 2009, 128, new BigDecimal("8000")));

        List<Book> are = new ArrayList<>(service.searchOfBooks("pri"));

        assertTrue(are.size() == 1);
        assertEquals("Principito", are.get(0).getTitle());

    }

    @Test
    @DisplayName("If wirted '' or null on the method return 0 positions in array")
    void ifThereNotTextOnTheMethodGetEmptySet() {
        //Books example but is not important :p
        service.addBook(exampleBook("kjsanda2j1"));
        service.addBook(exampleBook("kjsanda2j2"));
        service.addBook(exampleBook("kjsanda2j3"));
        Set<Book> res = service.searchOfBooks("");
        assertEquals(0, res.size());
    }

}