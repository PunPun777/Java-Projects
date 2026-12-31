# Contact Manager

A simple console-based Contact Management System developed using Java. This project allows users to manage their contacts through a menu-driven interface.

## Features

- **Add Contact:** Add a new contact with a name and 10-digit phone number.
- **View Contacts:** Display all saved contacts.
- **Search Contact:** Search for a contact using their exact name.
- **Update Contact:** Update an existing contact's name, phone number, or both.
- **Delete Contact:** Delete a contact using a case-insensitive name search.
- **Input Validation:** Validate contact names and phone numbers.
- **Duplicate Prevention:** Prevent adding contacts with duplicate names.
- **Interactive Menu:** Continuously display the menu until the user chooses to exit.

## Technologies Used

- Java
- IntelliJ IDEA
- Java Collections Framework

## Java Concepts Practised

- ArrayList
- Scanner class
- String methods
- Conditional statements (`if-else`, `switch`)
- Loops (`while`, `for`)
- Methods and modular programming
- Regular expressions (`matches()`)
- Input validation
- ArrayList operations:
    - `add()`
    - `get()`
    - `set()`
    - `remove()`
    - `contains()`
    - `indexOf()`

## Project Structure

```text
Contact-Manager/
└── src/
    └── main/
        └── java/
            └── org/
                └── example/
                    └── Main.java
```

## How to Run

1. Clone the repository:

   ```bash
   git clone https://github.com/PunPun777/Java-Projects.git
   ```

2. Open the `Java-Projects` folder in IntelliJ IDEA.

3. Navigate to:

   ```text
   Contact-Manager/src/main/java/org/example/Main.java
   ```

4. Run the `Main.java` file.

5. Choose an option from the menu to manage contacts.

## Sample Menu

```text
===========================
Contact Manager Menu:
1. Add a contact
2. View Contacts
3. Search a contact
4. Update a contact
5. Delete a contact
6. Exit

Choose an option (1-6):
```

## Future Enhancements

- Implement object-oriented programming using a separate `Contact` class.
- Store contacts permanently using file handling or a database.
- Add sorting functionality.
- Support searching by phone number.
- Improve input validation and error handling.

---

**Project Status:** Completed (Console-based implementation)