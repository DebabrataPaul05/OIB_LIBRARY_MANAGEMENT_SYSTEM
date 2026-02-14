import java.io.*;
import java.util.*;
import java.text.*;

class Student implements Serializable 
{
    String id;
    String name, roll, dept, email;
    int year, sem;
    ArrayList<Integer> issuedBooks = new ArrayList<>();
}

class Book implements Serializable 
{
    int id;
    String title, author, category;
    boolean available = true;
    String issuedTo = null;
}

class Transaction implements Serializable 
{
    String studentId;
    int bookId;
    String issueDate;
    String returnDate;
    double fine;
    long daysLate;

    public Transaction(String sid, int bid, String issueDate) 
    {
        this.studentId = sid;
        this.bookId = bid;
        this.issueDate = issueDate;
        this.returnDate = "Not Returned";
        this.fine = 0;
        this.daysLate = 0;
    }
}

public class LibrarySystem 
{

    static Scanner sc = new Scanner(System.in);

    static final String STUD_FILE = "students.dat";
    static final String BOOK_FILE = "books.dat";
    static final String TRANS_FILE = "transactions.dat";
    static final String QUERY_FILE = "queries.txt";

    static final int ADMIN_ID = 5678;

    public static void main(String[] args) 
    {

        while (true) 
        {

            System.out.println("\n===== LIBRARY SYSTEM =====");
            System.out.println("1. ADMIN");
            System.out.println("2. USERS");
            System.out.println("3. STUDENT LOGIN");
            System.out.println("4. EXIT");

            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) 
            {
                case 1: adminLogin(); break;
                case 2: userMenu(); break;
                case 3: studentLogin(); break;
                case 4: System.exit(0);
                default: System.out.println("Invalid Option!");
            }
        }
    }

    static HashMap<String, Student> loadStudents() 
    {
        try 
        {
            ObjectInputStream o = new ObjectInputStream(new FileInputStream(STUD_FILE));
            return (HashMap<String, Student>) o.readObject();
        } 
        catch (Exception e) 
        {
            return new HashMap<>();
        }
    }

    static HashMap<Integer, Book> loadBooks() 
    {
        try 
        {
            ObjectInputStream o = new ObjectInputStream(new FileInputStream(BOOK_FILE));
            return (HashMap<Integer, Book>) o.readObject();
        } 
        catch (Exception e) 
        {
            return new HashMap<>();
        }
    }

    static ArrayList<Transaction> loadTransactions() 
    {
        try 
        {
            ObjectInputStream o = new ObjectInputStream(new FileInputStream(TRANS_FILE));
            return (ArrayList<Transaction>) o.readObject();
        } 
        catch (Exception e) 
        {
            return new ArrayList<>();
        }
    }

    static void saveStudents(HashMap<String, Student> students) 
    {
        try 
        {
            ObjectOutputStream o = new ObjectOutputStream(new FileOutputStream(STUD_FILE));
            o.writeObject(students);
            o.close();
        } 
        catch (Exception e) 
        {
            System.out.println("Error saving students!");
        }
    }

    static void saveBooks(HashMap<Integer, Book> books) 
    {
        try 
        {
            ObjectOutputStream o = new ObjectOutputStream(new FileOutputStream(BOOK_FILE));
            o.writeObject(books);
            o.close();
        } 
        catch (Exception e) 
        {
            System.out.println("Error saving books!");
        }
    }

    static void saveTransactions(ArrayList<Transaction> transactions) 
    {
        try 
        {
            ObjectOutputStream o = new ObjectOutputStream(new FileOutputStream(TRANS_FILE));
            o.writeObject(transactions);
            o.close();
        } 
        catch (Exception e) 
        {
            System.out.println("Error saving transactions!");
        }
    }

    static void adminLogin() 
    {
        System.out.print("Enter Admin ID: ");
        int id = sc.nextInt();
        sc.nextLine();

        if (id == ADMIN_ID)
            adminMenu();
        else
            System.out.println("Wrong Admin ID!");
    }

    static void adminMenu() 
    {

        while (true) 
        {
            System.out.println("\n--- ADMIN PANEL ---");
            System.out.println("1. Add Student");
            System.out.println("2. Add Book");
            System.out.println("3. Delete Book");
            System.out.println("4. Issue Book");
            System.out.println("5. Return Book");
            System.out.println("6. View Student History");
            System.out.println("7. Back");

            int ch = sc.nextInt();
            sc.nextLine();

            switch (ch) 
            {
                case 1: addStudent(); break;
                case 2: addBook(); break;
                case 3: deleteBook(); break;
                case 4: issueBook(); break;
                case 5: returnBook(); break;
                case 6: viewHistory(); break;
                case 7: return;
                default: System.out.println("Invalid Option!");
            }
        }
    }

    static void addStudent() 
    {

        HashMap<String, Student> students = loadStudents();

        System.out.print("Enter Unique Student ID: ");
        String id = sc.nextLine().trim();

        if (id.isEmpty()) 
        {
            System.out.println("Student ID Cannot Be Empty!");
            return;
        }

        if (students.containsKey(id)) 
        {
            System.out.println("Student ID Already Exists!");
            return;
        }

        Student s = new Student();
        s.id = id;

        System.out.print("Name: "); s.name = sc.nextLine();
        System.out.print("Roll: "); s.roll = sc.nextLine();
        System.out.print("Dept: "); s.dept = sc.nextLine();
        System.out.print("Year: "); s.year = sc.nextInt();
        System.out.print("Sem: "); s.sem = sc.nextInt();
        sc.nextLine();
        System.out.print("Email: "); s.email = sc.nextLine();

        students.put(id, s);
        saveStudents(students);

        System.out.println("Student Registered Successfully!");
    }

    static void addBook() 
    {

        HashMap<Integer, Book> books = loadBooks();

        System.out.print("Book ID: ");
        int id = sc.nextInt();
        sc.nextLine();

        if (books.containsKey(id)) 
        {
            System.out.println("Book ID Already Exists!");
            return;
        }

        Book b = new Book();
        b.id = id;
        System.out.print("Title: "); b.title = sc.nextLine();
        System.out.print("Author: "); b.author = sc.nextLine();
        System.out.print("Category: "); b.category = sc.nextLine();

        books.put(id, b);
        saveBooks(books);

        System.out.println("Book Added Successfully!");
    }

    static void deleteBook() 
    {

        HashMap<Integer, Book> books = loadBooks();

        System.out.print("Enter Book ID: ");
        int id = sc.nextInt();
        sc.nextLine();

        if (!books.containsKey(id)) 
        {
            System.out.println("Book Not Found!");
            return;
        }

        books.remove(id);
        saveBooks(books);

        System.out.println("Book Deleted Successfully!");
    }

    // ================= USER SECTION =================

    static void userMenu() 
    {

        while (true) 
        {

            System.out.println("\n--- USER PANEL ---");
            System.out.println("1. View All Books");
            System.out.println("2. Search Book");
            System.out.println("3. Browse Category");
            System.out.println("4. Mail Query to Library");
            System.out.println("5. Back");

            int ch = sc.nextInt();
            sc.nextLine();

            HashMap<Integer, Book> books = loadBooks();

            switch (ch) 
            {

                case 1:
                    if (books.isEmpty())
                        System.out.println("No Books Available!");
                    else
                        for (Book b : books.values())
                            System.out.println(b.id + " | " + b.title +
                                    " | " + b.category +
                                    " | Available: " + b.available);
                    break;

                case 2:
                    System.out.print("Enter Title: ");
                    String title = sc.nextLine();
                    boolean found = false;

                    for (Book b : books.values()) 
                    {
                        if (b.title.equalsIgnoreCase(title)) 
                        {
                            found = true;
                            System.out.println(b.id + " | " + b.title +
                                    " | Available: " + b.available);
                        }
                    }

                    if (!found)
                        System.out.println("Book Not Found!");
                    break;

                case 3:
                    System.out.print("Enter Category: ");
                    String cat = sc.nextLine();
                    boolean catFound = false;

                    for (Book b : books.values()) 
                    {
                        if (b.category.equalsIgnoreCase(cat)) 
                        {
                            catFound = true;
                            System.out.println(b.id + " | " + b.title +
                                    " | Available: " + b.available);
                        }
                    }

                    if (!catFound)
                        System.out.println("No Books Found In This Category!");
                    break;

                case 4:
                    sendMailQuery();
                    break;

                case 5:
                    return;

                default:
                    System.out.println("Invalid Option!");
            }
        }
    }

    static void sendMailQuery() 
    {

        try 
        {
            System.out.print("Enter Your Name: ");
            String name = sc.nextLine();

            System.out.print("Enter Your Query: ");
            String query = sc.nextLine();

            FileWriter fw = new FileWriter(QUERY_FILE, true);

            fw.write("To: mckvielib@gmail.com\n");
            fw.write("From: " + name + "\n");
            fw.write("Message: " + query + "\n");
            fw.write("-----------------------------------\n");

            fw.close();

            System.out.println("Query Saved Successfully!");

        } 
        catch (Exception e) 
        {
            System.out.println("Error Sending Query!");
        }
    }


    static void studentLogin() 
    {

        HashMap<String, Student> students = loadStudents();
        HashMap<Integer, Book> books = loadBooks();
        ArrayList<Transaction> transactions = loadTransactions();

        System.out.print("Enter Student ID: ");
        String sid = sc.nextLine().trim();

        if (!students.containsKey(sid)) 
        {
            System.out.println("Invalid Student ID!");
            return;
        }

        Student s = students.get(sid);

        System.out.println("\nWelcome " + s.name);

        System.out.println("\n--- Borrowed Books ---");

        if (s.issuedBooks.isEmpty())
            System.out.println("No Books Currently Borrowed.");
        else
            for (int bid : s.issuedBooks)
                if (books.containsKey(bid))
                    System.out.println(books.get(bid).title);

        System.out.println("\n--- Transaction History ---");

        boolean found = false;

        for (Transaction t : transactions) 
        {
            if (t.studentId.equals(sid)) 
            {

                found = true;

                String bookName = books.containsKey(t.bookId)
                        ? books.get(t.bookId).title
                        : "Unknown";

                System.out.println("Book: " + bookName +
                        " | Issue: " + t.issueDate +
                        " | Return: " + t.returnDate +
                        " | Days Late: " + t.daysLate +
                        " | Fine: ₹" + t.fine);
            }
        }

        if (!found)
            System.out.println("No Transaction History Found.");
    }

    // ================= ISSUE & RETURN =================

    static void issueBook() 
    {

        HashMap<String, Student> students = loadStudents();
        HashMap<Integer, Book> books = loadBooks();
        ArrayList<Transaction> transactions = loadTransactions();

        System.out.print("Student ID: ");
        String sid = sc.nextLine().trim();

        if (!students.containsKey(sid)) 
        {
            System.out.println("Student ID Not Found!");
            return;
        }

        System.out.print("Book ID: ");
        int bid = sc.nextInt();
        sc.nextLine();

        if (!books.containsKey(bid)) 
        {
            System.out.println("Book ID Not Found!");
            return;
        }

        Student s = students.get(sid);
        Book b = books.get(bid);

        if (!b.available) 
        {
            System.out.println("Book Already Issued!");
            return;
        }

        if (s.issuedBooks.size() >= 3) 
        {
            System.out.println("Maximum 3 Books Allowed!");
            return;
        }

        System.out.print("Issue Date (dd-MM-yyyy): ");
        String date = sc.nextLine();

        b.available = false;
        b.issuedTo = sid;
        s.issuedBooks.add(bid);

        transactions.add(new Transaction(sid, bid, date));

        saveStudents(students);
        saveBooks(books);
        saveTransactions(transactions);

        System.out.println("Book Issued Successfully!");
    }

    static void returnBook() 
    {

        HashMap<String, Student> students = loadStudents();
        HashMap<Integer, Book> books = loadBooks();
        ArrayList<Transaction> transactions = loadTransactions();

        System.out.print("Student ID: ");
        String sid = sc.nextLine().trim();

        if (!students.containsKey(sid)) 
        {
            System.out.println("Student ID Not Found!");
            return;
        }

        System.out.print("Book ID: ");
        int bid = sc.nextInt();
        sc.nextLine();

        if (!books.containsKey(bid)) 
        {
            System.out.println("Book ID Not Found!");
            return;
        }

        Student s = students.get(sid);
        Book b = books.get(bid);

        if (b.available || !s.issuedBooks.contains(bid)) 
        {
            System.out.println("This Book Was Not Issued To This Student!");
            return;
        }

        System.out.print("Return Date (dd-MM-yyyy): ");
        String returnDate = sc.nextLine();

        for (Transaction t : transactions) 
        {

            if (t.bookId == bid && t.studentId.equals(sid)
                    && t.returnDate.equals("Not Returned")) 
                    {

                try 
                {

                    SimpleDateFormat sdf = new SimpleDateFormat("dd-MM-yyyy");
                    Date d1 = sdf.parse(t.issueDate);
                    Date d2 = sdf.parse(returnDate);

                    long totalDays = (d2.getTime() - d1.getTime()) / (1000 * 60 * 60 * 24);

                    if (totalDays > 15) 
                    {
                        t.daysLate = totalDays - 15;
                        t.fine = t.daysLate * 3;
                    }

                    t.returnDate = returnDate;

                    System.out.println("\n--- RETURN DETAILS ---");
                    System.out.println("Total Days Kept: " + totalDays);
                    System.out.println("Days Late: " + t.daysLate);
                    System.out.println("Fine: ₹" + t.fine);

                } 
                catch (Exception e) 
                {
                    System.out.println("Invalid Date Format!");
                    return;
                }
            }
        }

        b.available = true;
        b.issuedTo = null;
        s.issuedBooks.remove(Integer.valueOf(bid));

        saveStudents(students);
        saveBooks(books);
        saveTransactions(transactions);
    }

    static void viewHistory() 
    {
        studentLogin();
    }
}
