# Library FX

A small library management application built with **JavaFX**. It is a personal
study project for practicing object-oriented design and desktop UI development
with Java.

The app currently opens a window with a table listing the books available in the
library, showing each book's name, description, price and ISBN.

> This project is still under development. Features and structure may change.

## Current state

- JavaFX window with a `TableView` of products
- Domain model for authors, publishers and products
- Product types: physical books, ebooks, mini books and magazines
- Discount rules per product type (promotional products)
- In-memory product repository with sample data
- Shopping cart model (not yet connected to the UI)

## Tech stack

- Java 25
- JavaFX 21 (controls and FXML)
- Maven (with Maven Wrapper)
- JUnit 5 (configured, tests still to be added)

## Project structure

```
src/main/java/
├── module-info.java
└── com/joao/libraryfx/
    ├── Main.java                  # JavaFX application entry point
    ├── Author.java
    ├── Publisher.java
    ├── ShoppingCart.java
    ├── exception/
    │   └── NullAuthorException.java
    ├── products/
    │   ├── Product.java           # Product interface
    │   ├── Book.java              # Abstract book
    │   ├── FisicBook.java
    │   ├── Ebook.java
    │   ├── MiniBook.java
    │   ├── Magazine.java
    │   └── Promotional.java       # Discount behavior
    └── repository/
        └── ProductsRepository.java
```

## Running the application

You need **JDK 25** installed. The Maven Wrapper is included, so no separate
Maven installation is required.

```bash
./mvnw clean javafx:run
```

On Windows:

```bash
mvnw.cmd clean javafx:run
```

## Building

```bash
./mvnw clean package
```

## Roadmap ideas

- Connect the shopping cart to the interface
- Add, edit and remove products from the table
- Persist data instead of using in-memory sample data
- Add unit tests for the domain model
