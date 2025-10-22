package com.DanieLTheDev54.library.models;

import java.util.Objects;

public class Book {

    private Integer id;
    private Integer ownerId; // Nullable, null means the book is available
    private String title;
    private String author;
    private int publicationYear;
    private String language;

    // Default constructor
    public Book() {
    }

    // Constructor with all fields
    public Book(Integer id, Integer ownerId, String title, String author, int publicationYear, String language) {
        this.id = id;
        this.ownerId = ownerId;
        this.title = title;
        this.author = author;
        this.publicationYear = publicationYear;
        this.language = language;
    }

    // Getters and Setters
    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public Integer getOwnerId() {
        return ownerId;
    }

    public void setOwnerId(Integer ownerId) {
        this.ownerId = ownerId;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public int getPublicationYear() {
        return publicationYear;
    }

    public void setPublicationYear(int publicationYear) {
        this.publicationYear = publicationYear;
    }

    public String getLanguage() {
        return language;
    }

    public void setLanguage(String language) {
        this.language = language;
    }

    // toString() method for easy debugging
    @Override
    public String toString() {
        return "Book{" +
                "id=" + id +
                ", ownerId=" + ownerId +
                ", title='" + title + '\'' +
                ", author='" + author + '\'' +
                ", publicationYear=" + publicationYear +
                ", language='" + language + '\'' +
                '}';
    }

    // equals() and hashCode() for object comparison
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Book book = (Book) o;
        return id != null && id.equals(book.id); // Compares only ID for uniqueness
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }
}
