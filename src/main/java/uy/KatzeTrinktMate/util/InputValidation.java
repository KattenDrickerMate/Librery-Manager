package uy.KatzeTrinktMate.util;

import java.math.BigDecimal;

public class InputValidation {
    // Validations if a number is less that zero
    public static boolean numNegative(Long n) {
        return n == null || Long.signum(n) == -1;
    }

    public static boolean numNegative(int n) {
        return n < 0;
    }

    // Compare if the price of book is negative
    public static boolean priceNegative(BigDecimal p) {
        return p == null || p.compareTo(BigDecimal.ZERO) < 0;
    }

    // Validations if a texts is empty or has spaces characters
    public static boolean emptyText(String text) {
        return (text == null || text.isBlank()) ? false : true;
    }

    //Pregunta, es mejor hacer esto que comprobar en si si esta bien o mejor lo dejo como esta?
    // public static String checkText(String text) {
    // return (text == null || text.isBlank()) ? null : text.trim().toLowerCase();
    // }

}
