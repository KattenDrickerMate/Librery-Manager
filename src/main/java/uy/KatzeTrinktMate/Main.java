package uy.KatzeTrinktMate;

import java.math.BigDecimal;
import java.util.Scanner;

import uy.KatzeTrinktMate.model.Book;
import uy.KatzeTrinktMate.repository.MemorySaveBook;
import uy.KatzeTrinktMate.service.BookService;
import uy.KatzeTrinktMate.ui.ConsoleMenu;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        BookService service = new BookService(new MemorySaveBook());
        ConsoleMenu consoleMenu = new ConsoleMenu();
        consoleMenu.showMenu();
        
        //Por ahora muestra solo el toString() pero despues mostrara un mejor mensaje (o esa es la idea sino se deja asi :P) 
        service.addBook(new Book(1L, "1212321", "Fubol", "Pepe Mesi", 1281, 6, new BigDecimal("1000")));
        service.addBook(new Book(2L, "21312", "El Gato con botas", "Antonio Banderas", 1992, 21, new BigDecimal("300")));
        
    }
}
