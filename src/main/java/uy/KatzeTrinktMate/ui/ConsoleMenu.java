package uy.KatzeTrinktMate.ui;
import java.util.Scanner;

import uy.KatzeTrinktMate.Main;
import uy.KatzeTrinktMate.model.Book;
import uy.KatzeTrinktMate.service.BookService;

public class ConsoleMenu {
    public String start(Scanner sc){
            System.out.println("Hello User. Choice your option:");
            System.out.println("1)Show all books");
            System.out.println("2)Add book");
            System.out.println("3)Edit book");
            System.out.println("4)Delete book");
            System.out.println("5)Search Book");
            System.out.println("6)");
            System.out.println("7)Exit");
            String choice = sc.nextLine();

            return choice;
    }

    public Book AddNewBook(){
        return  null;
    }
}
