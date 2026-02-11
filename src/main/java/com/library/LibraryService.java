package com.library;

import java.util.ArrayList;
import java.util.List;

public class LibraryService {
    private List<Book> books;

    public LibraryService() {
        this.books = new ArrayList<>();
        // Seed some data
        books.add(new Book(1, "The Old Man and the Sea", "Ernest Hemingway", "Classic"));
        books.add(new Book(2, "Meditations", "Marcus Aurelius", "Philosophy"));
        books.add(new Book(3, "Moby Dick", "Herman Melville", "Adventure"));
        books.add(new Book(4, "The Art of War", "Sun Tzu", "Strategy"));
        books.add(new Book(5, "Sherlock Holmes: Complete Novels", "Arthur Conan Doyle", "Mystery"));
        books.add(new Book(6, "1984", "George Orwell", "Dystopian"));
        books.add(new Book(7, "The Great Gatsby", "F. Scott Fitzgerald", "Classic"));
        books.add(new Book(8, "Crime and Punishment", "Fyodor Dostoevsky", "Classic"));
        books.add(new Book(9, "Into the Wild", "Jon Krakauer", "Non-fiction"));
        books.add(new Book(10, "Fight Club", "Chuck Palahniuk", "Fiction"));
    }

    public List<Book> getAllBooks() {
        return books;
    }

    public Book getBook(int id) {
        return books.stream().filter(b -> b.getId() == id).findFirst().orElse(null);
    }
}
