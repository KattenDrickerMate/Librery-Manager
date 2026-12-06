package uy.KatzeTrinktMate;

import java.math.BigDecimal;
import java.util.Scanner;

import uy.KatzeTrinktMate.model.Book;
import uy.KatzeTrinktMate.ui.ConsoleMenu;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        ConsoleMenu menu = new ConsoleMenu();
        Book book1 = new Book(1L, "12321", "Fubol", "Pepe Mesi", 1281, 6, new BigDecimal("1000"));
        Book book2 = new Book(2L, "21312", "El Gato con botas", "Antonio Banderas", 1992, 21, new BigDecimal("300"));
        try {
            while (true){
            menu.start(in);
            }
        } catch (Exception e) {
            System.err.println(e.getMessage());
        } finally {
            in.close();
        }

    }
}
