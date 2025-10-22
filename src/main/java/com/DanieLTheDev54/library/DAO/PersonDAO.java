package com.DanieLTheDev54.library.DAO;

import com.DanieLTheDev54.library.models.Person;

import javax.sql.DataSource;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class PersonDAO {

    private final DataSource dataSource;

    // Constructor to initialize dataSource
    public PersonDAO(DataSource dataSource) {
        this.dataSource = dataSource;
    }

    // Helper method to create a Person object from a ResultSet
    private Person createPersonFromResultSet(ResultSet resultSet) throws SQLException {
        return new Person(
                resultSet.getInt("id"),
                resultSet.getInt("age"),
                resultSet.getString("firstName"),
                resultSet.getString("surname"),
                resultSet.getString("address"),
                resultSet.getString("phoneNumber"),
                resultSet.getString("email"),
                resultSet.getString("socialSecurityNumber")
        );
    }

    // Helper method to get a database connection
    private Connection getConnection() throws SQLException {
        return dataSource.getConnection();
    }

    // Get all people from the database
    public List<Person> getAllPeople() {
        String sql = "SELECT * FROM person";
        List<Person> people = new ArrayList<>();

        try (Connection connection = getConnection();
             Statement statement = connection.createStatement();
             ResultSet resultSet = statement.executeQuery(sql)) {

            while (resultSet.next()) {
                people.add(createPersonFromResultSet(resultSet));  // Using helper method
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }

        return people;
    }

    // Save a new person to the database
    public void save(Person person) {
        String sql = "INSERT INTO person (age, firstName, surname, address, phoneNumber, email, socialSecurityNumber) VALUES (?, ?, ?, ?, ?, ?, ?)";

        try (Connection connection = getConnection();
             PreparedStatement preparedStatement = connection.prepareStatement(sql)) {

            preparedStatement.setInt(1, person.getAge());
            preparedStatement.setString(2, person.getFirstName());
            preparedStatement.setString(3, person.getSurname());
            preparedStatement.setString(4, person.getAddress());
            preparedStatement.setString(5, person.getPhoneNumber());
            preparedStatement.setString(6, person.getEmail());
            preparedStatement.setString(7, person.getSocialSecurityNumber());

            preparedStatement.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // Get a person by their ID
    public Person getById(int id) {
        String sql = "SELECT * FROM person WHERE id = ?";
        Person person = null;

        try (Connection connection = getConnection();
             PreparedStatement preparedStatement = connection.prepareStatement(sql)) {

            preparedStatement.setInt(1, id);
            try (ResultSet resultSet = preparedStatement.executeQuery()) {
                if (resultSet.next()) {
                    person = createPersonFromResultSet(resultSet);  // Using helper method
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }

        return person; // Returns null if not found
    }

    // Update a person's details
    public void update(int id, Person person) {
        String sql = "UPDATE person SET age = ?, firstName = ?, surname = ?, address = ?, phoneNumber = ?, email = ?, " +
                "socialSecurityNumber = ? WHERE id = ?";

        try (Connection connection = getConnection();
             PreparedStatement preparedStatement = connection.prepareStatement(sql)) {

            preparedStatement.setInt(1, person.getAge());
            preparedStatement.setString(2, person.getFirstName());
            preparedStatement.setString(3, person.getSurname());
            preparedStatement.setString(4, person.getAddress());
            preparedStatement.setString(5, person.getPhoneNumber());
            preparedStatement.setString(6, person.getEmail());
            preparedStatement.setString(7, person.getSocialSecurityNumber());
            preparedStatement.setInt(8, id);

            preparedStatement.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // Delete a person from the database
    public void delete(int id) {
        String sql = "DELETE FROM person WHERE id = ?";

        try (Connection connection = getConnection();
             PreparedStatement preparedStatement = connection.prepareStatement(sql)) {

            preparedStatement.setInt(1, id);
            preparedStatement.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
