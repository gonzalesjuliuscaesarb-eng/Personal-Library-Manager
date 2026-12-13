package com.library.model;

public class Book extends LibraryItem {
    private String author;
    private String genre;

    public Book(String title, String author, String genre, int year) {
        super(title, year);
        setAuthor(author);
        this.genre = genre;
    }

    public void setAuthor(String author) {
        if (author == null || author.trim().isEmpty()) {
            throw new IllegalArgumentException("Author cannot be empty.");
        }
        this.author = author;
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