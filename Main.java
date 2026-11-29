import java.util.Scanner;
import java.util.ArrayList;
public class Main {
    static  ArrayList<Book> books = new ArrayList<>();
    static Scanner sc = new Scanner(System.in);

    static int readInt(String message)
    {
        while (true)
        {
            System.out.print(message);
            String input = sc.nextLine().trim();
            try
            {
                return Integer.parseInt(input);
            }
            catch (NumberFormatException e)
            {
                System.out.println("Please enter a valid number.");
            }
        }
    }
    public static void main(String[] args)
    {
        int choice;
        do
        {
            System.out.println("\n====== LIBRARY SYSTEM ======\n1. Add Book \n2. View Books \n3. Search Book \n4. Issue Book \n5. Return Book \n6. Exit");

            choice = readInt("Enter Choice: ");


            switch (choice) {
                case 1: addBook();    break;
                case 2: viewBooks();  break;
                case 3: searchBook(); break;
                case 4: issueBook();  break;
                case 5: returnBook(); break;
                case 6: System.out.println("Exiting..."); break;
                default: System.out.println("Invalid choice, enter 1-6.");
            }
        } while (choice != 6);
    }

    static Book findById(int id) // helper method
    {
        for (Book b : books)
        {
            if (b.id == id)
            {
                return b;
            }
        }
        return null;
    }

    static void addBook()
    {
        int id = readInt("Enter Book ID: ");
        if (findById(id) != null)
        {
            System.out.println("A book with this ID already exists!");
            return;
        }
        System.out.print("Enter Title: ");
        String title = sc.nextLine().trim();
        System.out.print("Enter Author: ");
        String author = sc.nextLine().trim();

        if (title.isEmpty())
        {
            System.out.println("Title cannot be empty!");
            return;
        }
        if (author.isEmpty())
        {
            System.out.println("Author cannot be empty!");
            return;
        }
        books.add(new Book(id, title, author));
        System.out.println("Book Added Successfully!");
    }

    static void viewBooks()
    {
        if(books.isEmpty())
        {
            System.out.println("No books in the library yet.");
            return;
        }
        for(Book b:books)
        {
            System.out.println(b.id+" | "+b.title+" | "+b.author+" | "+b.getStatus());
        }
    }

    static void searchBook()
    {
        System.out.print("Enter Book ID or Title: ");
        String key = sc.nextLine().trim();
        boolean found = false;
        for (Book b : books)
        {
            boolean idMatch = String.valueOf(b.id).equals(key);
            boolean titleMatch = b.title.toLowerCase().contains(key.toLowerCase());

            if (idMatch || titleMatch)
            {
                String status = b.issued ? "Issued" : "Available";
                System.out.println(b.id + " | " + b.title + " | " + b.author + " | " + status);
                found = true;
            }
        }
        if(!found)
        {
            System.out.println("Book not found.");
        }
    }


    static void issueBook()
    {
        int bookId = readInt("Enter Book ID: ");

        int studentId = readInt("Enter Student ID: ");

        Book b = findById(bookId);
        if (b == null)
        {
            System.out.println("Book not found.");
        }
        else if (b.issued)
        {
            System.out.println("Sorry, this book is already issued.");
        }
        else
        {
            b.issued = true;
            b.issuedTo = studentId;
            System.out.println("Book Issued Successfully!");
        }
    }

    static void returnBook()
    {
        int bookId = readInt("Enter Book ID: ");

        Book b = findById(bookId);
        if (b == null)
        {
            System.out.println("Book not found.");
        }
        else if (!b.issued)
        {
            System.out.println("This book was not issued.");
        }
        else
        {
            b.issued = false;
            b.issuedTo = 0;
            System.out.println("Book Returned Successfully!");
        }
    }
}
