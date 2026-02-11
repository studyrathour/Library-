package com.library;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class LibraryTest {

    @Test
    public void testBookCreation() {
        Book book = new Book(1, "Title", "Author", "Genre");
        assertEquals(1, book.getId());
        assertEquals("Title", book.getTitle());
        assertEquals("Author", book.getAuthor());
        assertEquals("Genre", book.getGenre());
    }

    @Test
    public void testLibraryService() {
        LibraryService service = new LibraryService();
        assertNotNull(service.getAllBooks());
        assertFalse(service.getAllBooks().isEmpty());
        assertEquals(10, service.getAllBooks().size());

        Book firstBook = service.getBook(1);
        assertNotNull(firstBook);
        assertEquals("The Old Man and the Sea", firstBook.getTitle());
    }
}
