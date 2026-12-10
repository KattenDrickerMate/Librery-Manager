package uy.KatzeTrinktMate.ui;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.NoSuchElementException;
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
        System.out.println("\nHello User");
        menu: while (true) {
            try {
                System.out.println("Choice your option:");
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
                            System.out.println("There not are books :P\n");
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
                        deleteABook(in);
                        break;
                    case "5":
                        break;
                    case "6":
                        break;
                    case "7", "exit":
                        System.out.println("\nWell, Good bye :D");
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
    //done
    private void addNewBook(Scanner sc) {
        System.out.println("Well, let's go to make the book :D\nIf you exit, write exit0");
        try {
            // we validation the data's book with methods have as parametrs the Scanner and prompt
            String nameBook = validateText(sc, "First, What is the name of book?");
            String isbnBook = validateText(sc, "Enter the ISBN of book: ");
            String booksAuthor = validateText(sc, "Enter the name of the book's author: ");
            int yearBook = parseValidNumber(sc, "Enter the year of book: ");
            int stockBook = parseValidNumber(sc, "Enter the stock for '" + nameBook + "' (or 0 if out of stock): ");
            BigDecimal priceBook = parsePrice(sc, "Finally, enter the price (numbers only): ");

            service.addBook(new Book(null, isbnBook, nameBook, booksAuthor, yearBook, stockBook, priceBook));
            System.out.println("The book " + nameBook + " is was added :D\n");
        } catch (OperationCanceledException | IllegalArgumentException | BookNotFoundException | DuplicateIsbnException
                    | InvalidBookException e) {
            System.out.println("Registration was canceled by user\n");
        }
    }

    private void deleteABook(Scanner in){
        try {
            System.out.println("What's book do you want to delete?\n type the name's book or the author's book");
            String bookSearch = in.nextLine();
            service.searchOfBooks(bookSearch);
        } catch (BookNotFoundException | IllegalArgumentException |NoSuchElementException e) {
            System.out.println();
        }
    }

    // done
    private static String validateText(Scanner sc, String prompt) {
        System.out.print(prompt);
        while (true) {
            String nameBook = sc.nextLine();
            if (nameBook.trim().toLowerCase().equals("exit0"))
                throw new OperationCanceledException("");
            if (InputValidation.emptyText(nameBook)) {
                System.out.println("Please, enter a name of a book. Can't be null");
                continue;
            }
            return nameBook.trim();
        }
    }

    // done
    private static int parseValidNumber(Scanner sc, String prompt) {
        while (true) {
            System.out.print(prompt);
            String numberText = sc.nextLine();
            if (numberText.trim().toLowerCase().equals("exit0"))
                throw new OperationCanceledException("");

            if (InputValidation.emptyText(numberText)) {
                System.out.println("Can't be blank. Please, write a number valid");
                continue;
            }
            int num = 0;
            try {
                num = Integer.parseInt(numberText.trim());
            } catch (NumberFormatException e) {
                System.out.println("You input a invalid number\n" + prompt);
                continue;
            }
            if (InputValidation.numNegative(num)) {// es true si el valor es negativo
                System.out.println("Data cannot be negative.\n" + prompt);
                continue;
            }
            return num;
        }
    }

    // This is maybe a prototype, because the method does't validate $ or ','
    private static BigDecimal parsePrice(Scanner sc, String promptPrice) {
        System.out.print(promptPrice);
        while (true) {
            String textPrice = sc.nextLine();
            if (textPrice.trim().toLowerCase().equals("exit0"))
                throw new OperationCanceledException("Registration was canceled by user");

            if (InputValidation.emptyText(textPrice)) {
                System.out.println("The price cannot be blank");
                continue;
            }
            BigDecimal price = null;
            try {
                price = new BigDecimal(textPrice.trim());
            } catch (NumberFormatException e) {
                System.out.println("Invalid input price. Write only number price\n" + promptPrice);
                continue;
            }
            if (InputValidation.priceNegative(price)) {
                System.out.println("The price cannot be negative");
                continue;
            }
            return price.setScale(2, RoundingMode.HALF_UP);
        }
    }
}
