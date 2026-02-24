import java.sql.*;
import java.util.ArrayList;
import java.util.List;
public class BooksDAO{
    private static Connection con;
    public BooksDAO(Connection con){
        this.con=con;
    }
        //==================INSERT=============================
    public void insertbook(Books book) throws SQLException{
        String sql = "INSERT INTO books (name,author,category) VALUES(?,?,?)";
        try(PreparedStatement ps = con.prepareStatement(sql)){
            ps.setString(1, book.getName());
            ps.setString(2, book.getauthor());
            ps.setString(3, book.getcategory());
            ps.executeUpdate();
        }
    }
    //=============VIEW BOOKS=======================================
        public static void allbooks() throws SQLException{
        String query = "SELECT * FROM books";
        Statement stmt = con.createStatement();  //prepares the sql query like write the query
        ResultSet rs = stmt.executeQuery(query); // execute the query 

        while (rs.next()) {
            int id = rs.getInt("id");
            String name = rs.getString("name");
            String author = rs.getString("author");
            String category = rs.getString("category");
            System.out.println("************************************************");
            System.out.println("ID        = " + id);
            System.out.println("BOOK-NAME     = " + name);
            System.out.println("AUTHOR'S NAME  = " + author);
            System.out.println("CATEGORY  = " + category);
        }
        rs.close();
        stmt.close();
    }
    //======================DELETE BOOKS================================
        public void deletestudent(int id) throws SQLException{
        String query =  "DELETE FROM books WHERE id = ?";
        try(PreparedStatement ps = con.prepareStatement(query)){
            ps.setInt(1, id);
            ps.executeUpdate();
        }
    }
}
