package com.DanieLTheDev54.library.controllers;

import com.DanieLTheDev54.library.DAO.BookDAO;
import com.DanieLTheDev54.library.DAO.PersonDAO;
import com.DanieLTheDev54.library.models.Person;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

/**
 * Controller for managing people (library users).
 * Handles CRUD operations and book unassignment.
 */
@RequestMapping("/person")
public class PersonController {

    private final PersonDAO personDAO;
    private final BookDAO bookDAO;

    public PersonController(PersonDAO personDAO, BookDAO bookDAO) {
        this.personDAO = personDAO;
        this.bookDAO = bookDAO;
    }

    // Displays all registered people
    @GetMapping("")
    public String showAllPeople(Model model) {
        model.addAttribute("people", personDAO.getAllPeople());
        return "person/index";
    }

    // Displays the form to create a new person
    @GetMapping("/new")
    public String showPersonForm(Model model) {
        model.addAttribute("person", new Person());
        return "person/form";
    }

    // Adds a new person to the database
    @PostMapping("")
    public String addPerson(@ModelAttribute("person") Person person) {
        personDAO.save(person);
        return "redirect:/person";
    }

    // Displays a specific person's details, including books they have borrowed
    @GetMapping("/{id}")
    public String showPerson(@PathVariable("id") int id, Model model) {
        model.addAttribute("person", personDAO.getById(id));
        model.addAttribute("books", bookDAO.getBooksByOwner(id));
        return "person/show";
    }

    // Displays the edit form for a specific person
    @GetMapping("/{id}/edit")
    public String editPerson(@PathVariable("id") int id, Model model) {
        model.addAttribute("person", personDAO.getById(id));
        return "person/edit";
    }

    // Updates a person's information
    @PostMapping("/{id}/update")
    public String updatePerson(@PathVariable("id") int id, @ModelAttribute("person") Person person) {
        personDAO.update(id, person);
        return "redirect:/person/" + id;
    }

    // Deletes a person from the database; if the person has books assigned, they will be automatically unassigned
    @PostMapping("/{id}/delete")
    public String deletePerson(@PathVariable("id") int id) {
        personDAO.delete(id);
        return "redirect:/person";
    }

    // Unassigns all books currently borrowed by a specific person
    @PostMapping("/{id}/free-books")
    public String freeAllBooks(@PathVariable("id") int personId) {
        bookDAO.unassignAllBooks(personId);
        return "redirect:/person/" + personId;
    }

}
