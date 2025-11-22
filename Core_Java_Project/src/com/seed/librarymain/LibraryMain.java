package com.seed.librarymain;

import java.util.HashSet;
import java.util.Set;
import com.seed.library.Book;
import com.seed.library.utility.PrintUtil;
import com.seed.library.utility.SortUtil;
import com.seed.library.utility.StoreUtil;

public class LibraryMain {
    public static void main(String[] args) {
        // StoreUtil object to store Book records
        StoreUtil<Book> record = new StoreUtil<>();

        // Book authors
        Set<String> authors1 = new HashSet<>();
        authors1.add("Suketu Mehta");

        Set<String> authors2 = new HashSet<>();
        authors2.add("James Gosling");

        Set<String> authors3 = new HashSet<>();
        authors3.add("Robert C. Martin");

        // Add books
        record.addRecord(new Book(101, "Java Fundamentals", authors2, 450.00));
        record.addRecord(new Book(102, "Clean Code", authors3, 650.00));
        record.addRecord(new Book(103, "Maximum City", authors1, 300.00));

        // Print total number of books
        System.out.println("Total number of books: " + record.getNoOfRecords());

        // Print all books
        PrintUtil.printRecords(record.getRecords());

        // Sort by Name
        System.out.println("\nSorting by Name...");
        SortUtil.sortByName(record.getRecords());
        PrintUtil.printRecords(record.getRecords());

        // Sort by Price
        System.out.println("\nSorting by Price...");
        SortUtil.sortByPrice(record.getRecords());
        PrintUtil.printRecords(record.getRecords());
    }
}
