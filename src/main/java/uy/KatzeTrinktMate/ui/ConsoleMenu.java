package uy.KatzeTrinktMate.ui;

import java.math.BigDecimal;
import java.util.Scanner;

import uy.KatzeTrinktMate.exception.*;
import uy.KatzeTrinktMate.model.Book;
import uy.KatzeTrinktMate.service.BookService;
import uy.KatzeTrinktMate.util.InputValidation;

public class ConsoleMenu {
    private final BookService service;

    public ConsoleMenu(BookService service) {
        this.service = service;
    }

    public void showMenu() {
        Scanner in = new Scanner(System.in);
        menu: while (true) {
            try {
                System.out.println("Hello User. Choice your option:");
                System.out.println("1)Show all books");
                System.out.println("2)Add book");
                System.out.println("3)Edit book");
                System.out.println("4)Delete book");
                System.out.println("5)Search Book");
                System.out.println("6)Adjust stock");
                System.out.println("7)Exit");
                String opt = in.nextLine().trim().toLowerCase();

                switch (opt) {
                    case "1":
                        if (service.listBooks().isEmpty())
                            System.out.println("There not are books :P");
                        for (Book allBooks : service.listBooks()) {
                            System.out.println(allBooks);
                        }
                        break;
                    case "2":
                        addNewBook(in);
                        break;
                    case "3":
                        break;
                    case "4":
                        break;
                    case "5":
                        break;
                    case "6":
                        break;
                    case "7", "exit":
                        System.out.println("Well, Good bye :D");
                        break menu;
                    default:
                        System.out.println("Please type a number from 1 to 7\n");
                        break;
                }

            } catch (IllegalArgumentException | BookNotFoundException | DuplicateIsbnException
                    | InvalidBookException e) {
                System.out.println("There is a error ->" + e.getMessage());
            }
        }
        in.close();

    }

    private void addNewBook(Scanner sc) {
        System.out.println("Well, let's go to make the book :D");
        validateText(sc, "First, What is the name of book?", "Please, enter a name of a book. Can't be null");
        parseValidNumber(sc, null, null);
        // There here validatidation if the all data is completed (in process)
        // if(service.addBook(libro en proceso) != null) break;
    }

    private static String validateText(Scanner sc, String prompt, String errorMessage) {
        System.out.println(prompt);
        String nameBook = sc.nextLine();
        while (InputValidation.emptyText(nameBook)) {
            System.out.println(errorMessage);
            nameBook = sc.nextLine();
        }
        return nameBook.trim();
    }

    private static int parseValidNumber(Scanner sc, String numberText, String prompt) {
        while (true) {
            if (InputValidation.emptyText(numberText)) {
                System.out.println("Can't be blank. Please, write a number valid");
                numberText = sc.nextLine();
                continue;
            }
            int num = 0;
            try {
                num = Integer.parseInt(numberText.trim());
            } catch (Exception e) {
                System.out.println("You input a invalid number\n" + prompt);
                numberText = sc.nextLine();
                continue;
            }
            if (InputValidation.numNegative(num)) {// es true si el valor es negativo
                System.out.println("Data cannot be negative.\n" + prompt);
                numberText = sc.nextLine();
                continue;
            }
            return num;
        }
    }

    // This is maybe a prototype, because the method does't validate $ or ','
    private static BigDecimal parsePrice(Scanner sc, String textPrice) {
        if (InputValidation.emptyText(textPrice)) {
            throw new IllegalArgumentException("The price cannot be blank");
        }
        BigDecimal price = new BigDecimal(textPrice.trim());
        if (InputValidation.priceNegative(price)) {
            throw new IllegalArgumentException("The price cannot be negative");
        }
        return price;
    }
}
