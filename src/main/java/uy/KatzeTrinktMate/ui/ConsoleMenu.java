package uy.KatzeTrinktMate.ui;

import java.util.NoSuchElementException;
import java.util.Scanner;

import uy.KatzeTrinktMate.exception.*;
import uy.KatzeTrinktMate.model.Book;
import uy.KatzeTrinktMate.service.BookService;

public class ConsoleMenu {
    private final BookService service;

    public ConsoleMenu(BookService service) {
        this.service = service;
    }

    public void showMenu() {
        Scanner in = new Scanner(System.in);
        try {
            menu: while (true) {
                System.out.println("Hello User. Choice your option:");
                System.out.println("1)Show all books");
                System.out.println("2)Add book");
                System.out.println("3)Edit book");
                System.out.println("4)Delete book");
                System.out.println("5)Search Book");
                System.out.println("6)Adjust stock");
                System.out.println("7)Exit");
                String opt = in.nextLine();

                switch (opt) {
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
        } catch ( IllegalArgumentException | BookNotFoundException | DuplicateIsbnException | InvalidBookException e) {
            System.out.println("There is a error ->" + e.getMessage());
        }
        in.close();

    }

    private Book addNewBook() {
        return null;
    }
}
