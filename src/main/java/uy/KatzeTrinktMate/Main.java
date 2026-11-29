package uy.KatzeTrinktMate;

import java.math.BigDecimal;

import uy.KatzeTrinktMate.model.Book;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Book libro = new Book(1L, "dsadas", "null", "null", 1999, 231, new BigDecimal("150.75"));
        System.out.println(libro.toString());
    }
}
