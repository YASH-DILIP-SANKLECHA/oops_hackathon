SDMCET Central Library Management System

A comprehensive web-based library management system built with Java, designed to streamline library operations and enhance user experience for both students and librarians.

OVERVIEW

The SDMCET Central Library Management System is a full-featured application that automates core library functions including book inventory management, student registrations, book borrowing/returning, and transaction tracking. This system facilitates seamless interaction between students and librarians while maintaining comprehensive records of all library activities.

FEATURES

For Students
- User Authentication: Secure login system for student accounts
- Book Browsing: Search and view available books in the library catalog
- Borrow Books: Request and borrow books with a maximum limit of 3 books per student
- Return Books: Simple book return process with automatic inventory updates
- Damage Reporting: Report damaged books and automatic fine calculation (₹1000 per book)
- Transaction History: Track personal borrowing history and fines

For Librarians
- Book Management: Add and remove books from the inventory
- Inventory Tracking: Monitor book availability, rack numbers, and copies
- Student Management: Maintain student records and borrow limits
- Librarian Management: Add and remove library staff members
- Damage Tracking: Record and manage book damage incidents
- Fine Management: Automatic calculation and tracking of damage fines

ARCHITECTURE

Technology Stack
- Backend: Java with Jakarta Servlets
- Database: MySQL
- Frontend: HTML, CSS, JSP
- Server: Servlet Container (Apache Tomcat compatible)

Project Structure

src/
├── main/
│   └── java/
│       └── com/
│           └── library/
│               ├── db/
│               │   └── DBConnection.java        (Database connection handler)
│               ├── model/
│               │   └── Student.java             (Student data model)
│               └── servlet/
│                   ├── AddBookServlet.java
│                   ├── AddLibrarianServlet.java
│                   ├── BorrowBookServlet.java
│                   ├── ReportDamageServlet.java
│                   ├── RemoveBookServlet.java
│                   ├── RemoveLibrarianServlet.java
│                   ├── StudentLoginServlet.java
│                   └── LibrarianLoginServlet.java
└── resources/
    └── style.css                                (UI Styling)

DATABASE SCHEMA

The system uses multiple MySQL databases:

bookdetailsdb
- Stores book information (ID, name, author, available copies, rack number)

studentdetailsdb
- Maintains student records (USN, name, borrowed copies count)

studentlogindb
- Handles student authentication

librarianlogindb
- Manages librarian credentials

borrowreturndb
- Tracks book borrowing and returning transactions

transactiondetailsdb
- Records financial transactions (fines, credits)

GETTING STARTED

Prerequisites
- Java Development Kit (JDK) 11 or higher
- Apache Tomcat 10.x or compatible servlet container
- MySQL Server 5.7 or higher
- Maven (optional, for dependency management)

Installation

1. Clone the Repository
   git clone https://github.com/YASH-DILIP-SANKLECHA/oops_hackathon.git
   cd oops_hackathon

2. Database Setup
   mysql -u root -p < database_setup.sql
   
   Create the following databases:
   - bookdetailsdb
   - studentdetailsdb
   - studentlogindb
   - librarianlogindb
   - borrowreturndb
   - transactiondetailsdb

3. Configure Database Connection
   
   Update DBConnection.java with your MySQL credentials:
   
   con = DriverManager.getConnection(
       "jdbc:mysql://localhost:3306/database_name",
       "your_username",
       "your_password"
   );

4. Deploy to Tomcat
   - Build the project and create a WAR file
   - Place the WAR file in Tomcat's webapps directory
   - Start the Tomcat server

5. Access the Application
   http://localhost:8080/oops_hackathon/

USAGE

Student Workflow
1. Log in with student credentials
2. View available books in the catalog
3. Borrow up to 3 books at a time
4. Return books when finished
5. Report any damaged books

Librarian Workflow
1. Log in with librarian credentials
2. Add new books to inventory
3. Remove books from circulation
4. Manage student accounts and details
5. Monitor damage reports and fine collection
6. Manage other librarian accounts

KEY CLASSES

DBConnection - Manages MySQL database connections
Student - Student data model with USN and name
AddBookServlet - Handles book addition with duplicate checks
BorrowBookServlet - Manages book borrowing with limits
ReportDamageServlet - Records book damage and applies fines
StudentLoginServlet - Authenticates student users
LibrarianLoginServlet - Authenticates librarian users

SECURITY FEATURES

- User authentication for students and librarians
- Database-backed credential verification
- Input validation in servlet handlers
- Prevention of duplicate book IDs

BUSINESS RULES

- Maximum 3 books per student at any time
- Minimum 1 copy required for book borrowing
- Automatic fine of ₹1000 for damaged books
- Duplicate book ID prevention
- Student validity verification

KNOWN LIMITATIONS & FUTURE ENHANCEMENTS

- Current implementation stores credentials in plain text (consider hashing in production)
- No automated email notifications for due dates
- Limited reporting capabilities
- Could benefit from transaction logging and audit trails
- Mobile-responsive UI improvements needed

LICENSE

This project was created as part of an academic hackathon. Please refer to any licensing agreements established by SDMCET.

CONTRIBUTORS

Developer: YASH-DILIP-SANKLECHA

SUPPORT & QUESTIONS

For issues, questions, or suggestions regarding this project, please open an issue on the GitHub repository.

EDUCATIONAL PURPOSE

This project demonstrates core Object-Oriented Programming (OOP) principles including:
- Encapsulation
- Data abstraction
- Model-View-Controller pattern
- Database integration with Java

Last Updated: June 2026
Repository: https://github.com/YASH-DILIP-SANKLECHA/oops_hackathon
