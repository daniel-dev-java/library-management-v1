package com.DanieLTheDev54.library.DAO;

import com.DanieLTheDev54.library.models.Book;

import javax.sql.DataSource;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class BookDAO {

    private final DataSource dataSource;

    // Constructor to initialize dataSource
    public BookDAO(DataSource dataSource) {
        this.dataSource = dataSource;
    }

    // Helper method to create a Book object from a ResultSet
    private Book createBookFromResultSet(ResultSet resultSet) throws SQLException {
        return new Book(
                resultSet.getInt("id"),
                resultSet.getObject("ownerId", Integer.class),  // Nullable foreign key
                resultSet.getString("title"),
                resultSet.getString("author"),
                resultSet.getInt("publicationYear"),
                resultSet.getString("language")
        );
    }

    // Helper method to get a connection from the DataSource
    private Connection getConnection() throws SQLException {
        return dataSource.getConnection();
    }

    // Get all books from the database
    public List<Book> getAllBooks() {
        String sql = "SELECT * FROM book";
        List<Book> books = new ArrayList<>();

        try (Connection connection = getConnection();
             Statement statement = connection.createStatement();
             ResultSet resultSet = statement.executeQuery(sql)) {

            while (resultSet.next()) {
                books.add(createBookFromResultSet(resultSet));  // Using helper method
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }

        return books;
    }

    // Save a new book to the database
    public void save(Book book) {
        String sql = "INSERT INTO book (ownerId, title, author, publicationYear, language) VALUES (?, ?, ?, ?, ?)";

        try (Connection connection = getConnection();
             PreparedStatement preparedStatement = connection.prepareStatement(sql)) {

            preparedStatement.setObject(1, book.getOwnerId());
            preparedStatement.setString(2, book.getTitle());
            preparedStatement.setString(3, book.getAuthor());
            preparedStatement.setInt(4, book.getPublicationYear());
            preparedStatement.setString(5, book.getLanguage());

            preparedStatement.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // Get a book by its ID
    public Book getById(int id) {
        String sql = "SELECT * FROM book WHERE id = ?";
        Book book = null;

        try (Connection connection = getConnection();
             PreparedStatement preparedStatement = connection.prepareStatement(sql)) {

            preparedStatement.setInt(1, id);

            try (ResultSet resultSet = preparedStatement.executeQuery()) {
                if (resultSet.next()) {
                    book = createBookFromResultSet(resultSet);  // Using helper method
                }
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return book;
    }



    // Update a book's details
    public void update(int id, Book book) {
        String sql = "UPDATE book SET title = ?, author = ?, publicationYear = ?, language = ? WHERE id = ?";

        try (Connection connection = getConnection();
             PreparedStatement preparedStatement = connection.prepareStatement(sql)) {

            preparedStatement.setString(1, book.getTitle());
            preparedStatement.setString(2, book.getAuthor());
            preparedStatement.setInt(3, book.getPublicationYear());
            preparedStatement.setString(4, book.getLanguage());
            preparedStatement.setInt(5, id);

            preparedStatement.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // Delete a book from the database
    public void delete(int id) {
        String sql = "DELETE FROM book WHERE id = ?";

        try (Connection connection = getConnection();
             PreparedStatement preparedStatement = connection.prepareStatement(sql)) {

            preparedStatement.setInt(1, id);
            preparedStatement.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // Assign a book to a person (set the book's owner)
    public void assignOwner(int bookId, int personId) {
        String sql = "UPDATE book SET ownerId = ? WHERE id = ?";

        try (Connection connection = getConnection();
             PreparedStatement preparedStatement = connection.prepareStatement(sql)) {

            preparedStatement.setInt(1, personId);
            preparedStatement.setInt(2, bookId);
            preparedStatement.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // Remove the owner of a book (make it available again)
    public void removeOwner(int bookId) {
        String sql = "UPDATE book SET ownerId = NULL WHERE id = ?";

        try (Connection connection = getConnection();
             PreparedStatement preparedStatement = connection.prepareStatement(sql)) {

            preparedStatement.setInt(1, bookId);
            preparedStatement.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // Get books by a specific owner
    public List<Book> getBooksByOwner(int personId) {
        List<Book> books = new ArrayList<>();
        String sql = "SELECT * FROM book WHERE ownerId = ?";

        try (Connection connection = getConnection();
             PreparedStatement preparedStatement = connection.prepareStatement(sql)) {

            preparedStatement.setInt(1, personId);
            ResultSet resultSet = preparedStatement.executeQuery();

            while (resultSet.next()) {
                books.add(createBookFromResultSet(resultSet));  // Using helper method
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }

        return books;
    }

    // Unassign all books of a specific person
    public void unassignAllBooks(int personId) {
        String sql = "UPDATE book SET ownerId = NULL WHERE ownerId = ?";

        try (Connection connection = getConnection();
             PreparedStatement preparedStatement = connection.prepareStatement(sql)) {

            preparedStatement.setInt(1, personId);
            preparedStatement.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
