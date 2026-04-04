package com.bangaram;

import java.util.ArrayList;

public class Library {
    ArrayList<Book> books = new ArrayList<>();

    public void addBook(Book b) {
        books.add(b);
    }

    public void viewBooks() {
        for (Book b : books) {
            System.out.println(b);
        }
    }

    public void issueBook(int id) {
        for (Book b : books) {
            if (b.id == id && !b.isIssued) {
                b.isIssued = true;
                System.out.println("Book Issued");
                return;
            }
        }
        System.out.println("Book not available");
    }

    public void returnBook(int id) {
        for (Book b : books) {
            if (b.id == id && b.isIssued) {
                b.isIssued = false;
                System.out.println("Book Returned");
                return;
            }
        }
        System.out.println("Invalid return");
    }

    public void deleteBook(int id) {
        books.removeIf(b -> b.id == id);
    }
}