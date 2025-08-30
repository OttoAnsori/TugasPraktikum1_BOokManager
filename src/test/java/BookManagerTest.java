package org.example;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import java.util.List;

public class BookManagerTest {

    private BookManager bookManager;
    private Book book1;
    private Book book2;

    @BeforeEach
    void setUp() {
        bookManager = new BookManager();
        book1 = new Book("The Lord of the Rings", "J.R.R. Tolkien", 2001);
        book2 = new Book("The Hobbit", "J.R.R. Tolkien", 2005);
    }

    @Test
    void testAddBookSuccessfully() {
        assertTrue(bookManager.addBook(book1));
        assertEquals(1, bookManager.getBookCount());
        assertTrue(bookManager.containsBook("The Lord of the Rings"));
    }

    @Test
    void testRemoveBookSuccessfully() {
        bookManager.addBook(book1);
        bookManager.addBook(book2);
        assertTrue(bookManager.removeBook("The Hobbit"));
        assertEquals(1, bookManager.getBookCount());
        assertFalse(bookManager.containsBook("The Hobbit"));
    }

    @Test
    void testFindBooksByAuthor() {
        bookManager.addBook(book1); // book1 author: J.R.R. Tolkien
        bookManager.addBook(book2); // book2 author: J.R.R. Tolkien

        List<Book> tolkienBooks = bookManager.findBooksByAuthor("J.R.R. Tolkien");
        assertEquals(2, tolkienBooks.size());
    }

    @Test
    void testFindBookByAuthor_NotFound() {
        bookManager.addBook(book1);
        List<Book> foundBooks = bookManager.findBooksByAuthor("Penulis Tidak Dikenal");
        assertTrue(foundBooks.isEmpty());
    }

    @Test
    void testGetAllBooksWhenEmpty() {
        List<Book> allBooks = bookManager.getAllBooks();
        assertEquals(0, allBooks.size());
    }

}