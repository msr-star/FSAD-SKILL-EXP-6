package com.library.controller;

import com.library.model.Book;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

@RestController
public class LibraryController {

    // In-memory list to store books added via POST
    private List<Book> bookList = new ArrayList<>();

    // Task 2: GET /welcome - returns a welcome message
    @GetMapping("/welcome")
    public String welcome() {
        return "Welcome to the Online Library System!";
    }

    // Task 3: GET /count - returns total number of books (integer)
    @GetMapping("/count")
    public int getBookCount() {
        return 150;
    }

    // Task 4: GET /price - returns a sample book price (double)
    @GetMapping("/price")
    public double getSamplePrice() {
        return 299.99;
    }

    // Task 5: GET /books - returns a list of book titles
    @GetMapping("/books")
    public List<String> getAllBooks() {
        return Arrays.asList(
            "The Great Gatsby",
            "To Kill a Mockingbird",
            "1984",
            "Pride and Prejudice",
            "The Alchemist"
        );
    }

    // Task 6: GET /books/{id} - returns book details using @PathVariable
    @GetMapping("/books/{id}")
    public String getBookById(@PathVariable int id) {
        return "Book Details - ID: " + id + " | Title: The Great Gatsby | Author: F. Scott Fitzgerald | Price: 299.99";
    }

    // Task 7: GET /search?title=... - accepts request parameter and returns confirmation
    @GetMapping("/search")
    public String searchBook(@RequestParam String title) {
        return "Search result for title: \"" + title + "\" - Book found in the library!";
    }

    // Task 8: GET /author/{name} - returns formatted message with author's name
    @GetMapping("/author/{name}")
    public String getAuthorDetails(@PathVariable String name) {
        return "Books by Author: " + name + " are available in our library. Visit us to explore their collection!";
    }

    // Task 9: POST /addbook - accepts a Book object from request body and adds to list
    @PostMapping("/addbook")
    public String addBook(@RequestBody Book book) {
        bookList.add(book);
        return "Book added successfully: " + book.getTitle() + " by " + book.getAuthor();
    }

    // Task 10: GET /viewbooks - returns all added Book objects
    @GetMapping("/viewbooks")
    public List<Book> viewBooks() {
        return bookList;
    }
}
