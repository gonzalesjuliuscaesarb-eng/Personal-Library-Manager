package com.library.service;

import com.library.model.LibraryItem;
import java.util.ArrayList;

public class Library {
    private final ArrayList<LibraryItem> items = new ArrayList<>();

    public void add(LibraryItem item) {
        items.add(item);
    }

    public void remove(int id) {
        for (int i = 0; i < items.size(); i++) {
            if (items.get(i).getId() == id) {
                items.remove(i);
                break;
            }
        }
    }

    public void update(int id, LibraryItem newItem) {
        for (int i = 0; i < items.size(); i++) {
            if (items.get(i).getId() == id) {
                items.set(i, newItem);
                break;
            }
        }
    }

    public ArrayList<LibraryItem> getAll() {
        return items;
    }

    public ArrayList<LibraryItem> search(String keyword) {
        if (keyword == null || keyword.trim().isEmpty()) return getAll();

        ArrayList<LibraryItem> results = new ArrayList<>();
        String lowerKeyword = keyword.toLowerCase();

        for (LibraryItem item : items) {
            String yearStr = String.valueOf(item.getYear());
            if (item.getTitle().toLowerCase().contains(lowerKeyword) ||
                    item.getAuthorOrIssue().toLowerCase().contains(lowerKeyword) ||
                    yearStr.contains(lowerKeyword) ||
                    item.getGenre().toLowerCase().contains(lowerKeyword)) {
                results.add(item);
            }
        }
        return results;
    }
}