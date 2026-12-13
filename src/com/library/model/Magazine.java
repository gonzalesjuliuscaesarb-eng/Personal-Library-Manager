package com.library.model;

public class Magazine extends LibraryItem {
    private int issueNumber;

    public Magazine(String title, int issueNumber, int year) {
        super(title, year);
        setIssueNumber(issueNumber);
    }

    public void setIssueNumber(int issueNumber) {
        if (issueNumber <= 0) throw new IllegalArgumentException("Issue number must be positive.");
        this.issueNumber = issueNumber;
    }

    @Override
    public String getType() { return "Magazine"; }

    @Override
    public String getAuthorOrIssue() { return String.valueOf(issueNumber); }

    @Override
    public String getGenre() { return "N/A"; }

    @Override
    public String getDetails() {
        return "Magazine: " + getTitle() + "\nIssue: " + issueNumber + "\nYear: " + getYear();
    }
}