package com.DanieLTheDev54.library.controllers;

import com.DanieLTheDev54.library.DAO.BookDAO;
import com.DanieLTheDev54.library.DAO.PersonDAO;
import com.DanieLTheDev54.library.models.Book;
import com.DanieLTheDev54.library.models.Person;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

/**
 * Controller for managing books in the library.
 * Handles CRUD operations, book assignments, and unassignments.
 */
@RequestMapping("/book")
public class BookController {

    private final BookDAO bookDAO;
    private final PersonDAO personDAO;

    public BookController(BookDAO bookDAO, PersonDAO personDAO) {
        this.bookDAO = bookDAO;
        this.personDAO = personDAO;
    }

    // Displays a list of all books in the library
    @GetMapping("")
    public String showAllBooks(Model model) {
        model.addAttribute("books", bookDAO.getAllBooks());
        return "book/index";
    }

    // Displays the form to add a new book
    @GetMapping("/new")
    public String showBookForm(Model model) {
        model.addAttribute("book", new Book());
        return "book/form";
    }

    // Saves a new book to the database
    @PostMapping("")
    public String addBook(@ModelAttribute("book") Book book) {
        bookDAO.save(book);
        return "redirect:/book";
    }

    // Displays details of a specific book, including owner information if assigned
    @GetMapping("/{id}")
    public String showBook(@PathVariable("id") int bookId, Model model) {

        Book book = bookDAO.getById(bookId);
        Person owner = null;
        if (book.getOwnerId() != null) {
            owner = personDAO.getById(book.getOwnerId()); // Fetch book owner if assigned
        }
        model.addAttribute("book", book);
        model.addAttribute("owner", owner);
        model.addAttribute("people", personDAO.getAllPeople());

        return "book/show";
    }

    // Displays the edit form for a book
    @GetMapping("/{id}/edit")
    public String editBook(@PathVariable("id") int id, Model model) {
        model.addAttribute("book", bookDAO.getById(id));
        return "book/edit";
    }

    // Updates book details
    @PostMapping("/{id}/update")
    public String updateBook(@PathVariable("id") int id, @ModelAttribute("book") Book book) {
        bookDAO.update(id, book);
        return "redirect:/book/" + id;
    }

    // Deletes a book from the database
    @PostMapping("/{id}/delete")
    public String deleteBook(@PathVariable("id") int id) {
        bookDAO.delete(id);
        return "redirect:/book";
    }

    // Assigns a book to a specific person
    @PostMapping("/{id}/assign")
    public String assignBook(@PathVariable("id") int bookId, @RequestParam("personId") int personId) {
        bookDAO.assignOwner(bookId, personId);
        return "redirect:/book/" + bookId;
    }

    // Unassigns a book, making it available again
    @PostMapping("/{id}/unassign")
    public String unassignBook(@PathVariable("id") int bookId) {
        bookDAO.removeOwner(bookId);
        return "redirect:/book/" + bookId;
    }


}
