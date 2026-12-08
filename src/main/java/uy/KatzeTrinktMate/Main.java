package uy.KatzeTrinktMate;

import java.math.BigDecimal;
import java.util.Scanner;

import javax.swing.text.html.parser.DTD;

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

        //Por ahora muestra solo el toString() pero despues mostrara un mejor mensaje (o esa es la idea sino se deja asi :P) 
        service.addBook(new Book(1L, "1212321", "Fubol", "Pepe Mesi", 1281, 6, new BigDecimal("1000")));
        service.addBook(new Book(2L, "21312", "El Gato con botas", "Antonio Banderas", 1992, 21, new BigDecimal("300")));
        
        menu: while (true) {
            try {

                int choice = Integer.parseInt(menu.start(in));

                switch (choice) {
                    case 1:
                        if (service.listBooks().isEmpty())
                            System.out.println("There not are books :P");
                        for (Book allBooks : service.listBooks()) {
                            System.out.println(allBooks);
                        }
                        break;
                    case 2:
                        menu.AddNewBook();
                        break;
                    case 3:
                        break;
                    case 4:
                        break;
                    case 5:
                        break;
                    case 6:
                        break;
                    case 7:
                        System.out.println("Well, Good bye :D");
                        break menu;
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
