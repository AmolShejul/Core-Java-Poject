package com.seed.library.utility;

import java.util.Comparator;
import com.seed.library.Book;

public class CompareBooksByPrice implements Comparator<Book> {
    @Override
    public int compare(Book b1, Book b2) {
        if (b1 == null || b2 == null) {
            return 0;
        }
        return Double.compare(b1.getPrice(), b2.getPrice());
    }
}
