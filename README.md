# 📚 Exercise 05: Library Management System

![Java](https://img.shields.io/badge/java-%23ED8B00.svg?style=for-the-badge&logo=openjdk&logoColor=white)
![Spring](https://img.shields.io/badge/spring-%236DB33F.svg?style=for-the-badge&logo=spring&logoColor=white)
![Hibernate](https://img.shields.io/badge/Hibernate-59666C?style=for-the-badge&logo=Hibernate&logoColor=white)
![PostgreSQL](https://img.shields.io/badge/PostgreSQL-316192?style=for-the-badge&logo=postgresql&logoColor=white)
![Status](https://img.shields.io/badge/Status-Kindof%20Done-orange?style=for-the-badge)

## 🎯 Project Overview
This project is a technical exercise focused on mastering database relationship integration. It simulates a **Library Management System** by combining **One-to-One** and **Many-to-Many** mappings, challenging developers to handle data persistence, JSON serialization, and performance optimization.

## 🏗️ Domain Model & Entities

The system architecture is built around three core entities:

### 1. User
* **ID**: Primary Key.
* **Name**: The person's full name.
* **Contact**: One-to-One link to a specific `Contact` record.
* **Borrowed Books**: Many-to-Many link to several `Book` records.

### 2. Contact
* **ID**: Primary Key.
* **Email**: The user's primary email.
* **Phone**: The user's phone number.

### 3. Book
* **ID**: Primary Key.
* **Title**: The title of the book.
* **Author**: The author's name.



---

## 🛠️ Functional Requirements

1.  **Unified User Creation**: The system must allow creating a `User` and their associated `Contact` information in a single request (utilizing cascading persistence).
2.  **Book Inventory**: Ability to register new books in the system.
3.  **Loan Endpoint**: An endpoint to link a `Book` to a `User` (populating the Many-to-Many join table).
4.  **Comprehensive Profile Query**: An endpoint to retrieve a user by ID that includes:
    * Basic identity data.
    * Linked contact details.
    * A list of all books currently in the user's possession.

---

## 🚀 Key Learning Objectives

* **Relationship Integration**: Successfully managing how multiple mapping types coexist within the same business logic.
* **JSON Composition**: Building structured API responses without triggering "Circular Reference" or "StackOverflow" errors.
* **LAZY Loading Management**: Learning how to fetch data from the database efficiently without causing `LazyInitializationException` or the N+1 query problem.
* **Cascading Rules**: Configuring `CascadeType` appropriately (e.g., ensuring that deleting a User deletes their Contact but *not* the borrowed Books).

---

## 📋 API Structure Example (User Profile)

When querying a user, the response should follow this structure:

```json
{
  "id": 1,
  "name": "Jane Doe",
  "contact": {
    "id": 101,
    "email": "jane.doe@example.com",
    "phone": "+1 555-123-456"
  },
  "booksBorrowed": [
    {
      "id": 501,
      "title": "Effective Java",
      "author": "Joshua Bloch"
    },
    {
      "id": 502,
      "title": "Design Patterns",
      "author": "Gang of Four"
    }
  ]
}
```
