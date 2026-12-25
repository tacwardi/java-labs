package edu.course.lab04;

import org.junit.jupiter.api.Test;
import java.util.HashMap;

import static org.junit.jupiter.api.Assertions.*;

class BookTest {

    @Test
    void equalBooksFindSameValue() {
        Book first = new Book("123", "Java Basics");
        Book second = new Book("123", "Java Programming");

        HashMap<Book, String> books = new HashMap<>();

        books.put(first, "Available");

        assertNotSame(first, second);
        assertEquals(first, second);
        assertEquals(first.hashCode(), second.hashCode());
        assertEquals("Available", books.get(second));
    }

    @Test
    void booksWithDifferentIsbnAreNotEqual() {
        Book first = new Book("123", "Java");
        Book second = new Book("456", "Java");

        assertNotEquals(first, second);
    }

    @Test
    void bookIsNotEqualToNullOrOtherType() {
        Book book = new Book("123", "Java");

        assertFalse(book.equals(null));
        assertFalse(book.equals("123"));
    }

    @Test
    void rejectsInvalidBookData() {
        assertThrows(IllegalArgumentException.class,
                () -> new Book(null, "Java"));

        assertThrows(IllegalArgumentException.class,
                () -> new Book("", "Java"));

        assertThrows(IllegalArgumentException.class,
                () -> new Book("123", null));

        assertThrows(IllegalArgumentException.class,
                () -> new Book("123", " "));
    }
}