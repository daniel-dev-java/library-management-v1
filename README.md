**Library Management System (Basic Implementation)**

A simple Spring MVC-based web application for managing a library's books and users, built intentionally with low-level 
tools to provide minimal abstraction and demonstrate fundamental concepts.

**Project Overview**

This application allows librarians to:

✅ Add, edit, and delete books and users (people).
✅ Assign books to users and track borrowed books.
✅ Unassign books when returned.
✅ View all books and all users.
✅ "Free All Books" for a user returning multiple books.

This is the first version of the project, using a low-level approach for learning purposes. The next version might 
introduce Spring Boot, Hibernate, and Spring Data JPA for better abstraction and efficiency.

**Technologies Used**

This project is built without high-level abstractions to demonstrate core concepts. The technologies used include:

✅ Java 17
✅ Spring MVC (without Spring Boot)
✅ Thymeleaf and HTML (for frontend templating)
✅ JDBC API (manual database connection, instead of Spring Data JPA)
✅ PostgreSQL (relational database)
✅ SQL (manual schema definition, no ORM tools)
✅ Tomcat 9 (as a local server)
✅ Maven (for dependency management)

This setup provides full control over configuration using XML-based configuration instead of annotations.

**Database Architecture**

This project uses a relational database structure with a one-to-many relationship:

✅ Users (Person): stores user details (name, age, contact information). Each user can borrow multiple books.

✅ Books (Book): stores book details (title, author, year, language). Each book can be assigned to only one user at a time. 
Once returned, it becomes available for reassignment.

**How It Works**

✅ Home Page: Two buttons → "View People" and "View Books."
✅ People Page: List of all registered users (clickable).
✅ Books Page: List of all registered books (clickable).
✅ Assigning Books: If a book is available, a dropdown lets the librarian assign it to a user.
✅ Returning Books: A button unassigns the book, making it available.
✅ Editing & Deleting: Both users and books can be edited or deleted.
✅ "Free All Books" Button: Unassigns all books of one user at once.

**Limitations & Future Improvements**

✅ No Pagination: designed for moderate data sizes; performance may drop with large datasets.
✅ No Input Validation: data is not validated on the frontend or backend (to be fixed in the next version).
✅ No Security Features: open access; no authentication or authorization.

**Installation & Running Locally**

✅ Set up PostgreSQL: create a new PostgreSQL database (library_db) and run the SQL script (schema.sql) to create tables.

✅ Configure Database Credentials: set database URL, username, and password in database.properties.

✅ Build and Run the Project: deploy the .war file to Tomcat (webapps/), start Tomcat and visit: http://localhost:8080/ 

**Next Versions**

The next iterations of this project might use Spring Boot, Hibernate, Spring Data JPA, and other tools to: 

✅ Add proper input validation.
✅ Improve performance with pagination.
✅ Enhance security with authentication.

**License**

This project is open-source. Feel free to modify and use it for learning purposes.

0803251337*