# Contact Management System — v1.0

A Java-based console application for managing personal and professional contacts.

---

## Features

| Feature         | Description                                      |
|----------------|--------------------------------------------------|
| Add Contact     | Store name, phone number, and email address      |
| View Contacts   | Display all saved contacts                       |
| Search Contact  | Look up a contact by name                        |
| Update Contact  | Modify phone or email for an existing contact    |
| Delete Contact  | Remove a contact from the list                   |

---

## Requirements

- **Java 17 or higher** (uses switch expressions)
- No external libraries required

---

## How to Compile & Run

### Step 1 — Compile

Open a terminal in the `ContactManagementApp` folder and run:

```bash
javac -d out src/contactmanagement/*.java
```

This compiles all source files into the `out/` directory.

### Step 2 — Run

```bash
java -cp out contactmanagement.ContactApp
```

---

## Project Structure

```
ContactManagementApp/
├── README.md
├── src/
│   └── contactmanagement/
│       ├── Contact.java          # Data model
│       ├── ContactManager.java   # Business logic
│       └── ContactApp.java       # Main entry point & menu UI
└── out/                          # Compiled .class files (created after compile)
```

---

## Usage

After launching, use the numbered menu:

```
  ┌──────────────────────────┐
  │         MAIN MENU        │
  ├──────────────────────────┤
  │  1. Add Contact          │
  │  2. View Contacts        │
  │  3. Search Contact       │
  │  4. Update Contact       │
  │  5. Delete Contact       │
  │  6. Exit                 │
  └──────────────────────────┘
```

- Contacts are stored **in memory** for the duration of the session.
- Names are **case-insensitive** for search, update, and delete.
- Duplicate names are not allowed.

---

## Quick Compile & Run (One-liner)

```bash
mkdir -p out && javac -d out src/contactmanagement/*.java && java -cp out contactmanagement.ContactApp
```
