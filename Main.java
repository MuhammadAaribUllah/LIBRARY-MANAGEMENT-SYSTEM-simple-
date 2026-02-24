import java.sql.Connection;
import java.sql.SQLException;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        System.out.println("Library Management System");
        int initiate = 1;
        String author;
        String name;
        String category;
        while (initiate == 1) {
            System.out.println("What do want to do?");
            System.out.println("PRESS 0 to exit ");
            System.out.println("PRESS 2 to insert BOOK");
            System.out.println("PRESS 3 to view all BOOKS");
            System.out.println("PRESS 4 to DELETE A BOOK");
            Scanner sc = new Scanner(System.in);
            int choice = sc.nextInt();
            if (choice == 0) {
                sc.close();
                break;
            }
            if (choice == 2) {
                System.out.println("INSERT WINDOW");

                try {
                    // 1. Read input
                    System.out.println("Enter book name:");
                    name = sc.nextLine();
                    sc.nextLine(); // clear buffer

                    System.out.println("Enter author's  Name:");
                    author = sc.nextLine();

                    System.out.println("Enter category" );
                    System.out.println("fiction or nonfiction");
                    category = sc.nextLine();

                    // 2. Create Student object
                    Books book = new Books(name,author,category);

                    // 3. Get DB connection
                    Connection con = DBConnection.getConnection();

                    // 4. Create DAO and insert
                    BooksDAO BooksDAO  = new BooksDAO(con);
                    BooksDAO.insertbook(book);

                    System.out.println("Book inserted successfully!");
                    break;

                } catch (SQLException e) {
                    System.out.println("Database error: " + e.getMessage());
                }
            }
            if (choice==3) {
                System.out.println("ALL BOOKS");
                try{
                Connection con = DBConnection.getConnection();
                BooksDAO studentDAO = new BooksDAO(con);
                BooksDAO.allbooks();
                break;
                }
                catch(SQLException e){
                    e.getMessage();
                }
            }
            if (choice==4){
                System.out.println("DELETION WINDOW");
                System.out.println("ENTER BOOK ID TO DELETE");
                try{
                    int delid= sc.nextInt();
                    Connection con = DBConnection.getConnection();
                    BooksDAO studentDAO = new BooksDAO(con);
                    studentDAO.deletestudent(delid);
                    break;
                }
                catch(SQLException e ){
                    e.getMessage();
                }
            }
            sc.close();
            
        }
    }
}


