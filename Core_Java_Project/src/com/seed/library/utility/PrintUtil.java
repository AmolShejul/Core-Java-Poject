package com.seed.library.utility;

import java.util.List;

public class PrintUtil {

    public static <T> void printRecords(List<T> records) {
        if (records == null || records.isEmpty()) {
            System.out.println("No records to display.");
            return;
        }

        System.out.println("---- Records ----");
        for (T record : records) {
            System.out.println(record);
        }
        System.out.println("-----------------");
    }
}
