package uy.KatzeTrinktMate.ui;

import java.util.Scanner;

import uy.KatzeTrinktMate.model.Book;
import uy.KatzeTrinktMate.repository.MemorySaveBook;
import uy.KatzeTrinktMate.Main;
import uy.KatzeTrinktMate.service.BookService;

public class ConsoleMenu {
    Main menu = new Main();
    BookService service = new BookService(new MemorySaveBook());

    public void showMenu() {
        Scanner in = new Scanner(System.in);

        menu: while (true) {
        System.out.println("Hello User. Choice your option:");
        System.out.println("1)Show all books");
        System.out.println("2)Add book");
        System.out.println("3)Edit book");
        System.out.println("4)Delete book");
        System.out.println("5)Search Book");
        System.out.println("6)Adjust stock");
        System.out.println("7)Exit");
        String choice = in.nextLine();

        
            switch (choice) {
                case "1":
                    if (service.listBooks().isEmpty())
                        System.out.println("There not are books :P");
                    for (Book allBooks : service.listBooks()) {
                        System.out.println(allBooks);
                    }
                    break;
                case "2":
                    addNewBook();
                    break;
                case "3":
                    break;
                case "4":
                    break;
                case "5":
                    break;
                case "6":
                    break;
                case "7":
                    System.out.println("Well, Good bye :D");
                    break menu;
                default:
                    System.out.println("Please type a number from 1 to 7\n");
                    break;
            }
        }
        in.close();
    }

    public Book addNewBook() {
        return null;
    }
}
