package com.seed.library.utility;

import java.util.Comparator;
import com.seed.library.Book;

public class CompareBooksByName implements Comparator<Book> {
    @Override
    public int compare(Book b1, Book b2) {
        if (b1 == null || b2 == null || b1.getName() == null || b2.getName() == null) {
            return 0;
        }
        return b1.getName().compareToIgnoreCase(b2.getName());
    }
}
