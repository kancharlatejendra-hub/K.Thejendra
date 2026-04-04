package com.bangaram;

public class Book {
    int id;
    String name;
    boolean isIssued;

    public Book(int id, String name) {
        this.id = id;
        this.name = name;
        this.isIssued = false;
    }

    public String toString() {
        return id + " - " + name + (isIssued ? " (Issued)" : " (Available)");
    }
}