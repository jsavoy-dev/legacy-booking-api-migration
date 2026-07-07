# Legacy Booking API Migration

A Spring Boot REST API that migrates a legacy vacation-booking back-end to a modern, maintainable framework — built to support a front-end team that had been blocked by undocumented bugs and years of accumulated tech debt.

## Overview

The original back-end powering this vacation booking platform was decades old, undocumented, and its original developer was long gone. The front-end team (Angular/JavaScript) was hitting unexplained bugs whenever they sent requests or fetched data, with no one left who understood the legacy system well enough to troubleshoot it.

This project rebuilds the mission-critical functionality — customer records, vacation and excursion listings, cart management, and checkout — as a modern Spring Boot API, prioritizing maintainability and clear, predictable behavior over the original system's undocumented quirks.

## Features

- **Customer management** — create, read, update customer records
- **Vacation & excursion catalog** — browse vacations and their associated excursions, organized by country/division
- **Shopping cart** — add, update, and manage cart items ahead of checkout
- **Checkout / purchase processing** — dedicated service layer handling the cart-to-purchase workflow

## Architecture

- **Entities:** `Customer`, `Country`, `Division`, `Vacation`, `Excursion`, `Cart`, `CartItem`
- **Data layer:** Spring Data JPA repositories for standard CRUD, exposed via Spring Data REST (see `RestDataConfig`) for auto-generated, HAL-compliant endpoints
- **Business logic:** a dedicated `CheckoutController` / `CheckoutService` layer handles the purchase workflow — logic that doesn't fit a simple repository-backed endpoint
- **Seed data:** `BootStrapData` populates the database with sample records for local development/demo purposes

## Tech Stack

- Java, Spring Boot
- Spring Data JPA + Spring Data REST
- Hibernate
- MySQL
- Maven

## Running Locally

**Prerequisites:** Java, Maven, MySQL running locally

1. Create a local MySQL database (default expected name: `full-stack-ecommerce`)
2. Set your database credentials as environment variables (no credentials are hardcoded in this repo):
   ```
   export DB_USERNAME=your_mysql_username
   export DB_PASSWORD=your_mysql_password
   ```
3. Run the application:
   ```
   ./mvnw spring-boot:run
   ```
4. The API will be available at `http://localhost:8080`

## What This Project Demonstrates

- Migrating and modernizing a legacy, undocumented back-end without a full system rewrite
- Combining auto-generated Spring Data REST endpoints with custom business-logic controllers where CRUD alone isn't enough
- Relational data modeling across a multi-entity booking domain (customers, catalog, cart, checkout)
- Externalized configuration — no hardcoded credentials, environment-variable-driven setup

## Notes

Originally built as part of a software engineering course focused on legacy system migration; cleaned up and restructured here as a standalone project.