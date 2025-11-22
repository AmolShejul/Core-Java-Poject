package com.seed.library.utility;

import java.util.Collections;
import java.util.List;
import com.seed.library.Book;

public class SortUtil {

    // Sort by name (ascending)
    public static void sortByName(List<Book> books) {
        if (books == null || books.isEmpty()) {
            System.out.println("No books to sort by name.");
            return;
        }
        Collections.sort(books, new CompareBooksByName());
        System.out.println("Books sorted by name successfully!");
    }

    // Sort by price (ascending)
    public static void sortByPrice(List<Book> books) {
        if (books == null || books.isEmpty()) {
            System.out.println("No books to sort by price.");
            return;
        }
        Collections.sort(books, new CompareBooksByPrice());
        System.out.println("Books sorted by price successfully!");
    }
}
