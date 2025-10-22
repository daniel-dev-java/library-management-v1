-- Table: person
-- Stores library users' information.
-- 'id' is auto-generated as the primary key.
-- 'age', 'first_name', and 'surname' store personal details.
-- 'address', 'phone_number', and 'email' store contact information.
-- 'social_security_number' uniquely identifies a person in Finland.

create table person
(
    id                   serial primary key,
    age                  int,
    firstName            varchar(100),
    surname              varchar(100),
    address              varchar(300),
    phoneNumber          varchar(100),
    email                varchar(200),
    socialSecurityNumber varchar(100)
);

-- Table: book
-- Stores library book information.
-- 'id' is auto-generated as the primary key.
-- 'ownerId' references 'person.id', stores the ID of the person currently holding the book and is NULL if unassigned.
-- If a person is deleted, 'ownerId' is set to NULL (book becomes available).
-- 'title' and 'author' store the book's name and author.
-- 'publicationYear' stores the year the book was published.
-- 'language' indicates the language in which the book is written.

create table book
(
    id              serial primary key,
    ownerId         int null references person (id) on delete set null,
    title           varchar(200),
    author          varchar(200),
    publicationYear int,
    language        varchar(100)
);