package com.library.model;

@SuppressWarnings("unused")
public interface Borrowable {
    boolean borrow(String name);
    void returnItem();
    boolean isBorrowed();
    String getBorrower();
}