# LibraryV2

A simple Java console application for managing a small library system.

This project allows you to:
- register users,
- list available books,
- borrow books,
- return books,
- list active loans.

## Table of Contents

- [Overview](#overview)
- [Project Structure](#project-structure)
- [Requirements](#requirements)
- [Menu Options](#menu-options)
- [Core Classes](#core-classes)
- [Current Notes](#current-notes)
- [Future Improvements](#future-improvements)

## Overview

`LibraryV2` models a basic library workflow using object-oriented design in Java. The application runs in the terminal and uses in-memory lists to store books, users, and loans during execution.

## Project Structure

```text
LibraryV2/
├── Book.java
├── User.java
├── Loan.java
├── Library.java
└── LibrarySystem.java
```

## Requirements

- Java 8+ (Java 11+ recommended)
- Terminal or command line


## Menu Options

When the program starts, it displays the following menu:

1. Register a new user
2. Display available books
3. Borrow a book
4. Return a book
5. List current loans
6. Exit

You can continue interacting with the menu until you choose to stop.

## Core Classes

### `Book`
Represents a book in the library.
- Fields: title, author, availability
- Responsibility: store and expose book information

### `User`
Represents a library user.
- Fields: name, email, static user ID counter
- Responsibility: store user identity data

### `Loan`
Represents a borrowing transaction.
- Fields: user, book, loan date, return date
- Responsibility: track active and returned loans

### `Library`
Main business logic class.
- Manages collections of books, users, and loans
- Handles user registration, borrowing, returning, and listing operations

### `LibrarySystem`
Application entry point (`main`).
- Builds initial data (sample books/users)
- Displays menu and handles terminal input

## Current Notes

- Data is not persisted: all information is lost when the application exits.
- The application starts with pre-registered books and users for testing.
- Input and business validation are partially implemented and can be expanded.

## Future Improvements

- Persist data using files or a database
- Improve user ID handling and formatting
- Add stronger input validation and error handling
- Add unit tests for `Library` operations
- Refine menu flow for user registration feedback
