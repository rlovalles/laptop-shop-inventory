# Your Next Laptop: Inventory Manager

A Spring Boot inventory app for a made-up laptop shop aimed at CS 
students. Laptops are the products, and parts like SSDs, keyboards, 
and chargers make them up. I built it from a starter template as part of my WGU coursework.

## Features

- Custom storefront UI with an About page
- Sample inventory of 5 laptops and 5 parts, loaded only when the database is empty
- Buy Now button that lowers a product's stock by one and shows a success or failure page
- Min and max inventory fields on parts, with validation on add and update
- Error messages when a product update would drop a part below its minimum
- Unit tests for the min and max fields

## Tech stack

Java 17, Spring Boot 2.6, Spring Data JPA, Thymeleaf, H2, Maven, JUnit

## Running it

1. Clone the repo and open it in IntelliJ (or run from the terminal)
2. Run ./mvnw spring-boot:run (or .\mvnw spring-boot:run on Windows)
3. Go to http://localhost:8080

The H2 database is saved to your home folder, so data sticks around between runs.

## Screenshots

![Main screen](screenshots/laptop-shop-mainscreen.png)
![About page](screenshots/laptop-shop-about.png)
![Validation error](screenshots/laptop-shop-validation-error.png)
![Purchase confirmation](screenshots/laptop-buy-now.png)