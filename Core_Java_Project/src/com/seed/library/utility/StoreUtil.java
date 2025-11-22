package com.seed.library.utility;

import java.util.ArrayList;
import java.util.List;

public class StoreUtil<T> {
    private List<T> records;

    public StoreUtil() {
        this.records = new ArrayList<>();
    }

    public List<T> getRecords() {
        return records;
    }

    public void addRecord(T record) {
        records.add(record);
    }

    public int getNoOfRecords() {
        return records.size();
    }
}
