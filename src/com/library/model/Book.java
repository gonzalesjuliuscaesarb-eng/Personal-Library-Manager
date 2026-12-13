package com.library.model;

public class Book extends LibraryItem {
    private String author;
    private String genre;

    public Book(String title, String author, String genre, int year) {
        super(title, year);
        this.author = author;
        this.genre = genre;
    }

    @Override
    public String getType() { return "Book"; }

    @Override
    public String getAuthorOrIssue() { return author; }

    @Override
    public String getGenre() { return genre; }

    @Override
    public String getDetails() {
        return "Book: " + getTitle() + "\nAuthor: " + author + "\nGenre: " + genre + "\nYear: " + getYear();
    }
}