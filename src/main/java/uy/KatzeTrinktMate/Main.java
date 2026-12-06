package uy.KatzeTrinktMate;

import java.math.BigDecimal;
import java.util.Scanner;

import uy.KatzeTrinktMate.model.Book;
import uy.KatzeTrinktMate.repository.BookRepository;
import uy.KatzeTrinktMate.repository.MemorySaveBook;
import uy.KatzeTrinktMate.service.BookService;
import uy.KatzeTrinktMate.ui.ConsoleMenu;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void limpiarConsola() {
        System.out.print("\033[H\033[2J");
        System.out.flush();
    }

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        ConsoleMenu menu = new ConsoleMenu();
        MemorySaveBook saveBook = new MemorySaveBook();
        BookService service = new BookService(saveBook);
        Book book1 = new Book(1L, "1212321", "Fubol", "Pepe Mesi", 1281, 6, new BigDecimal("1000"));
        Book book2 = new Book(2L, "21312", "El Gato con botas", "Antonio Banderas", 1992, 21, new BigDecimal("300"));
        boolean state = true;

        service.addBook(book1);
        service.listBooks();
        while (state) {
            try {

                int choice = Integer.parseInt(menu.start(in));

                switch (choice) {
                    case 1:
                        if(service.listBooks() == null) System.out.println("There is not books :P");
                        for (Book allBooks: service.listBooks()) {
                            System.out.println(allBooks);
                        }
                    
                        break;
                    case 2:
                        service.addBook(book1);
                        System.out.println("Book added :3");
                        break;
                    case 7:
                        System.out.println("Well, Good bye :D");
                        state = false;
                        break;
                    default:
                        System.out.println("Invalid options");
                        break;

                }

            } catch (Exception e) {
                System.err.println(e.getMessage());
            }
        }
        in.close();
    }
}
