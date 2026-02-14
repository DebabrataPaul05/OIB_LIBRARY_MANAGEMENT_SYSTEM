# OIB_LIBRARY_MANAGEMENT_SYSTEM
Library Management System (using Java)

The Library Management System is a console-based Java application designed to manage students, books, and library transactions in an organized and efficient manner. The system provides separate access for administrators, general users, and students, ensuring structured control over library operations. All data is stored using Java Serialization, allowing records to persist even after the program is closed.

The administrator panel allows secure access using a predefined admin ID. From this panel, the admin can register new students, add books to the system, delete books, issue books to students, return books, and view student transaction history. Each student is assigned a unique ID and can borrow a maximum of three books at a time. The system ensures that a book cannot be issued if it is already borrowed.

The user panel allows general users to view all available books, search books by title, browse books by category, and send queries to the library. Queries are saved in a text file for future reference. This section provides read-only access to book information and communication functionality.

Students can log in using their unique student ID to view their currently borrowed books and complete transaction history. The system records issue dates and return dates for each transaction. When a book is returned, the system calculates the number of days the book was kept and applies a fine if it exceeds 15 days. The fine is calculated at a fixed rate per late day, and complete return details are displayed to the admin.

The project demonstrates core Java concepts including object-oriented programming, file handling, serialization and deserialization, collections such as HashMap and ArrayList, and date handling using SimpleDateFormat. It models a real-world library workflow in a structured and modular manner and can be extended further by integrating a graphical user interface, database connectivity, authentication security, or automated notification systems.
