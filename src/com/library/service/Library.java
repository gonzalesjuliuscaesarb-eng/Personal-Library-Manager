package com.library.service;

import com.library.model.Book;
import com.library.model.LibraryItem;
import com.library.model.Magazine;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Scanner;

public class Library {
    private final ArrayList<LibraryItem> items = new ArrayList<>();

    public void add(LibraryItem item) { items.add(item); }

    public void remove(int id) {
        for (int i = 0; i < items.size(); i++) {
            if (items.get(i).getId() == id) { items.remove(i); break; }
        }
    }

    public void update(int id, LibraryItem newItem) {
        for (int i = 0; i < items.size(); i++) {
            if (items.get(i).getId() == id) { items.set(i, newItem); break; }
        }
    }

    public ArrayList<LibraryItem> getAll() { return items; }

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

    public void save(File file) throws IOException {
        PrintWriter writer = new PrintWriter(new FileWriter(file));
        for (LibraryItem item : items) {
            writer.println(item.getType() + "," + item.getTitle() + "," +
                    item.getAuthorOrIssue() + "," + item.getGenre() + "," +
                    item.getYear() + "," + item.isBorrowed() + "," +
                    (item.getBorrower() == null ? "" : item.getBorrower()));
        }
        writer.close();
    }

    public void load(File file) throws IOException {
        items.clear();
        Scanner scanner = new Scanner(file);
        while (scanner.hasNextLine()) {
            String[] parts = scanner.nextLine().split(",", -1);
            if (parts.length == 7) {
                String type = parts[0];
                String title = parts[1];
                String creator = parts[2];
                String genre = parts[3];
                int year = Integer.parseInt(parts[4]);
                boolean isBorrowed = Boolean.parseBoolean(parts[5]);
                String borrower = parts[6];

                LibraryItem item;
                if (type.equals("Book")) {
                    item = new Book(title, creator, genre, year);
                } else {
                    item = new Magazine(title, Integer.parseInt(creator), year);
                }

                if (isBorrowed) item.borrow(borrower);
                items.add(item);
            }
        }
        scanner.close();
    }
}