package uy.KatzeTrinktMate.ui;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Optional;
import java.util.Scanner;

import uy.KatzeTrinktMate.exception.BookNotFoundException;
import uy.KatzeTrinktMate.exception.DuplicateIsbnException;
import uy.KatzeTrinktMate.exception.InvalidBookException;
import uy.KatzeTrinktMate.exception.OperationCanceledException;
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
                            System.out.println("There are not books :P\n");
                        for (Book allBooks : service.listBooks()) {
                            System.out.println(allBooks);
                        }
                        break;
                    case "2":
                        addNewBook(in);
                        break;
                    case "3":
                        editABook(in);
                        break;
                    case "4":
                        deleteABook(in);
                        break;
                    case "5":
                        searchBookList(in);
                        break;
                    case "6":
                        adjustingStock(in);
                        break;
                    case "7", "exit", "exit0":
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

    // done option 2
    private void addNewBook(Scanner sc) {
        System.out.println("Well, let's go to make the book :D\nIf you exit, write exit0");
        try {
            // we validation the data's book with methods have as parametrs the Scanner and
            // prompt
            String nameBook = validateText(sc, "First, What is the name of book?");
            String isbnBook = validateText(sc, "Enter the ISBN of book: ");
            String booksAuthor = validateText(sc, "Enter the name of the book's author: ");
            int yearBook = parseValidNumber(sc, "", "Enter the year of book: ");
            int stockBook = parseValidNumber(sc, "",
                    "Enter the stock for '" + nameBook + "' (or 0 if out of stock): ");
            BigDecimal priceBook = parsePrice(sc, "", "Finally, enter the price (numbers only): ");

            service.addBook(new Book(null, isbnBook, nameBook, booksAuthor, yearBook, stockBook, priceBook));
            System.out.println("The book " + nameBook + " is was added :D\n");
        } catch (OperationCanceledException | IllegalArgumentException | BookNotFoundException | DuplicateIsbnException
                | InvalidBookException e) {
            System.out.println("There is was happend something -> " + e);
        }
    }

    // in process option 3
    private void editABook(Scanner in) {
        try {
            Optional<Book> newData = chooseBook(in, "Enter the book to edit data: ");
            newData.ifPresent(oldBook -> {
                // Input new data
                System.out.println("Enter the new data (press entre to skip)");
                String newIsbn = validateSameText(in, oldBook.getIsbn(),
                        "Do you change the book's isbn?\nISBN (current:" + oldBook.getIsbn()
                                + ", press Enter to keep): ");
                String newTitle = validateSameText(in, oldBook.getTitle(),
                        "Enter new title:\nTitle (current:" + oldBook.getTitle() + ", press Enter to keep):");
                String newAuthor = validateSameText(in, oldBook.getAuthor(),
                        "Enter the new name of author\nAuthor (current:" + oldBook.getAuthor()
                                + ", press Enter to keep):");
                int newYear = parseValidNumber(in, String.valueOf(oldBook.getYear()),
                        "Enter the new year\nYear (current:" + oldBook.getYear() + ", press Enter to keep):");
                BigDecimal newPrice = parsePrice(in, String.valueOf(oldBook.getPrice()),
                        "Enter the new price\nPrice (current:" + oldBook.getPrice() + ", press Enter to keep):");

                service.editBook(oldBook.getId(),
                        new Book(oldBook.getId(), newIsbn, newTitle, newAuthor, newYear, oldBook.getStock(), newPrice));
                System.out.println("The book was edited :D");
            });
        } catch (BookNotFoundException | IllegalArgumentException | NoSuchElementException
                | OperationCanceledException | DuplicateIsbnException | InvalidBookException e) {
            System.out.println(e.getMessage() + ". The book wasn't update");
        }

    }

    // done option 4
    private void deleteABook(Scanner in) {
        try {
            Optional<Book> bookToDelete = chooseBook(in,
                    "Enter the book title or author to delete :D ");
            bookToDelete.ifPresent(book -> {
                String confirm = validateText(in,
                        "Delete \"" + book.getTitle() + "\"? Type 'yes' to confirm or anything else to cancel:\n")
                        .toLowerCase();
                switch (confirm) {
                    case "yes", "y", "yeah", "si":
                        service.deleteBook(book.getId());
                        System.out.println("Book is was deleted :D");
                        break;
                    default:
                        throw new OperationCanceledException("Registration was canceled by user");
                }

            });

        } catch (BookNotFoundException | IllegalArgumentException | NoSuchElementException
                | OperationCanceledException e) {
            System.out.println(e.getMessage());
        }
    }

    // done option 5
    private void searchBookList(Scanner in) {
        try {
            String bookSearch = validateText(in, "Type the book what do you search:");
            List<Book> listBooks = new ArrayList<>(service.searchOfBooks(bookSearch));
            if (listBooks.isEmpty()) {
                System.out.println("Book not found");
                return;
            }
            System.out.println("There are book in based do you writed: ");
            listBooks.forEach(System.out::println);

        } catch (BookNotFoundException | IllegalArgumentException | NoSuchElementException
                | OperationCanceledException e) {
            System.out.println(e.getMessage());
        }
    }

    // done option 6
    private void adjustingStock(Scanner in) {
        try {
            // variable to save a book of user was search
            Optional<Book> bookStock = chooseBook(in, "Enter the book title or author to update its stock:");

            bookStock.ifPresent(book -> {
                int oldStock = book.getStock();
                int inputStock = 0;
                opt: while (true) {
                    String optStock = validateText(in,
                            "Do you want to add(1) or remove(2) the stock of '" + book.getTitle() + "': ");
                    switch (optStock.toLowerCase()) {
                        case "add", "1", "a":
                            inputStock = parseValidNumber(in, "null",
                                    "How many do you want to add? (current actual: " + oldStock + ") ");
                            System.out.println("\nIf you don't want to make changes, enter 0");
                            break opt;
                        case "remove", "2", "r", "rm":
                            inputStock = -parseValidNumber(in, "null",
                                    "How many do you want to remove? (current Stock: " + oldStock + ") ");
                            break opt;
                        default:
                            System.out.println("Invalid input");
                            break;
                    }

                }

                Book newStock = service.adjustStock(book.getId(), inputStock);
                if (inputStock == 0) {
                    System.out.println("No changes were made");
                } else {
                    System.out
                            .println("Stock updated. Old stock: " + oldStock + "\nNew stock: " + newStock.getStock());
                }
            });

        } catch (BookNotFoundException | IllegalArgumentException | NoSuchElementException
                | OperationCanceledException | InvalidBookException e) {
            System.out.println(e.getMessage());
        }
    }

    // Methods for validating or filtering books

    // done
    private Optional<Book> chooseBook(Scanner in, String prompt) {
        // validateText valida si escribio el usuario algo, si no asi, le pide que
        // escriba algo.
        // Para cancelar la busqueda escribes "exit0"
        String bookSearch = validateText(in, prompt);
        // service.searchOfBooks return a Set a book's colletion. if return
        List<Book> listBooks = new ArrayList<>(service.searchOfBooks(bookSearch));
        if (listBooks.isEmpty()) {
            System.out.println("Book not found");
            return Optional.empty();
        }

        System.out.println("What's book do you want to choice?: ");
        for (int i = 0; i < listBooks.size(); i++)
            System.out.println((i + 1) + ") " + listBooks.get(i));

        while (true) {
            int choiceInt = parseValidNumber(in, "",
                    "\nEnter the book number(is between 1 and " + listBooks.size() + "): ");

            if (choiceInt > 0 && choiceInt <= listBooks.size()) {
                return Optional.of(listBooks.get(choiceInt - 1));
            }
            System.out.println("Invalid option. Enter choice between 1 and " + listBooks.size());
        }
    }

    // done
    private static String validateText(Scanner sc, String prompt) {
        System.out.print(prompt);
        while (true) {
            String nameBook = sc.nextLine();
            if (nameBook.trim().toLowerCase().equals("exit0"))
                throw new OperationCanceledException("Operation was canceled by user");
            if (InputValidation.emptyText(nameBook)) {
                System.out.println("The text can't be null");
                continue;
            }
            return nameBook.trim();
        }
    }

    // done
    private static String validateSameText(Scanner in, String oldData, String prompt) {
        System.out.print(prompt);
        String newData = in.nextLine().trim();
        if (newData.equalsIgnoreCase("exit0"))
            throw new OperationCanceledException("Registration was canceled by user");
        if (newData.isEmpty()) {
            return oldData;
        }
        return newData;
    }

    // done
    private static int parseValidNumber(Scanner sc, String oldNum, String prompt) {
        while (true) {
            System.out.print(prompt);
            String numberText = sc.nextLine();

            if (numberText.trim().toLowerCase().equals("exit0"))
                throw new OperationCanceledException("Operation was canceled by user");

            if (InputValidation.emptyText(numberText)) {
                if (!InputValidation.emptyText(oldNum.trim())) {
                    numberText = oldNum;
                } else {
                    System.out.println("Can't be blank. Please, write a valid number");
                    continue;
                }
            }

            int num = 0;
            try {
                num = Integer.parseInt(numberText.trim());
            } catch (NumberFormatException e) {
                System.out.println("Write a valid number");
                continue;
            }
            if (InputValidation.numNegative(num)) {// es true si el valor es negativo
                System.out.println("Data cannot be negative.");
                continue;
            }
            return num;
        }
    }

    // This is maybe a prototype, because the method does't validate $ or ','
    // but for now is done
    private static BigDecimal parsePrice(Scanner sc, String oldPrice, String promptPrice) {
        System.out.print(promptPrice);
        while (true) {
            String textPrice = sc.nextLine();
            if (textPrice.trim().toLowerCase().equals("exit0"))
                throw new OperationCanceledException("Registration was canceled by user");

            if (InputValidation.emptyText(textPrice)) {
                if (!InputValidation.emptyText(oldPrice.trim())) {
                    textPrice = oldPrice.trim();
                } else {
                    System.out.println("The price cannot be blank. Please, write a valid number");
                    continue;
                }
            }
            BigDecimal price = null;
            try {
                price = new BigDecimal(textPrice.trim());
            } catch (NumberFormatException e) {
                System.out.println("Write a valid number for the price");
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