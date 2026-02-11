package com.library;

import io.javalin.Javalin;
import io.javalin.http.Context;
import io.javalin.http.staticfiles.Location;
import java.util.List;

public class Main {
    private static final LibraryService libraryService = new LibraryService();

    public static void main(String[] args) {
        Javalin app = Javalin.create(config -> {
            // Serve static files from src/main/resources/public
            config.staticFiles.add("/public", Location.CLASSPATH);
        }).start(7000);

        app.get("/api/books", ctx -> {
             // Simulate network latency to show off the loading icon
            try {
                Thread.sleep(1500);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
            List<Book> books = libraryService.getAllBooks();
            ctx.json(books);
        });

        System.out.println("Server started on http://localhost:7000");
    }
}
