package com.library.model;

public abstract class LibraryItem implements Borrowable {
    private static int nextId = 1;

    private final int id;
    private String title;
    private int year;
    private boolean borrowed;
    private String borrower;

    public LibraryItem(String title, int year) {
        this.id = nextId++;
        setTitle(title);
        setYear(year);
    }

    public int getId() { return id; }
    public String getTitle() { return title; }
    public int getYear() { return year; }

    @Override
    public boolean isBorrowed() { return borrowed; }

    @Override
    public String getBorrower() { return borrower; }

    public void setTitle(String title) {
        if (title == null || title.trim().isEmpty()) {
            throw new IllegalArgumentException("Title cannot be empty.");
        }
        this.title = title;
    }

    public void setYear(int year) {
        int currentYear = java.time.Year.now().getValue();
        if (year < 1450 || year > currentYear) {
            throw new IllegalArgumentException("Year must be between 1450 and " + currentYear + ".");
        }
        this.year = year;
    }

    @Override
    public boolean borrow(String name) {
        if (borrowed) return false;
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Borrower name cannot be empty.");
        }
        this.borrowed = true;
        this.borrower = name;
        return true;
    }

    @Override
    public void returnItem() {
        this.borrowed = false;
        this.borrower = null;
    }

    public abstract String getType();
    public abstract String getAuthorOrIssue();
    public abstract String getGenre();
    public abstract String getDetails();
}