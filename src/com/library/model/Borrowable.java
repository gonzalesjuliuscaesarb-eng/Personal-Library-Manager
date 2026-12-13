package com.library.model;

public interface Borrowable {
    boolean borrow(String name);
    void returnItem();
    boolean isBorrowed();
    String getBorrower();
}