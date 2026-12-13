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
        this.title = title;
        this.year = year;
    }

    public int getId() { return id; }
    public String getTitle() { return title; }
    public int getYear() { return year; }

    @Override
    public boolean isBorrowed() { return borrowed; }

    @Override
    public String getBorrower() { return borrower; }

    @Override
    public boolean borrow(String name) {
        if (borrowed) return false;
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