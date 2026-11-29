import java.sql.*;
public class LibraryDAO {
    public void insertBook(Book b) {
        try {
            Connection con = DBConnection.getConnection();
            String sql = "INSERT INTO books VALUES (?, ?, ?, ?)";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, b.bookId);
            ps.setString(2, b.bookName);
            ps.setString(3, b.author);
            ps.setInt(4, b.availableCopies);
            ps.executeUpdate();
            System.out.println("Book inserted successfully!");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    public void displayBooks() {
        try {
            Connection con = DBConnection.getConnection();
            String sql = "SELECT * FROM books";
            PreparedStatement ps = con.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                System.out.println("Book ID: " + rs.getInt("bookId"));
                System.out.println("Book Name: " + rs.getString("bookName"));
                System.out.println("Author: " + rs.getString("author"));
                System.out.println("Available Copies: "+ rs.getInt("availableCopies"));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    public void registerMember(LibraryMember m) {
        try {
            Connection con = DBConnection.getConnection();
            String sql = "INSERT INTO members VALUES (?, ?, ?)";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, m.memberId);
            ps.setString(2, m.memberName);
            ps.setString(3, m.memberType);
            ps.executeUpdate();
            System.out.println("Member registered successfully!");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    public void searchBook(int id) {
        try {
            Connection con = DBConnection.getConnection();
            String sql = "SELECT * FROM books WHERE bookId = ?";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                System.out.println("Book Found!");
                System.out.println("Book Name: " + rs.getString("bookName"));
                System.out.println("Author: " + rs.getString("author"));
                System.out.println("Available Copies: "+ rs.getInt("availableCopies"));
            } else {
                System.out.println("Book not found!");
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    public void issueBook(int id) {
        try {
            Connection con = DBConnection.getConnection();
            String sql = "UPDATE books SET availableCopies = "+ "availableCopies - 1 "+ "WHERE bookId = ? AND availableCopies > 0";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, id);
            int rows = ps.executeUpdate();
            if (rows > 0) {
                System.out.println("Book issued successfully!");
            } else {
                System.out.println("Book unavailable or invalid ID!");
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    public void returnBook(int id) {
        try {
            Connection con = DBConnection.getConnection();
            String sql = "UPDATE books SET availableCopies = " + "availableCopies + 1 WHERE bookId = ?";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, id);
            int rows = ps.executeUpdate();
            if (rows > 0) {
                System.out.println("Book returned successfully!");
            } else {
                System.out.println("Book not found!");
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    public void displayAvailableBooks() {
        try {
            Connection con = DBConnection.getConnection();
            String sql = "SELECT * FROM books WHERE availableCopies > 0";
            PreparedStatement ps = con.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                System.out.println("\nBook ID: " + rs.getInt("bookId"));
                System.out.println("Book Name: " + rs.getString("bookName"));
                System.out.println("Author: " + rs.getString("author"));
                System.out.println("Available Copies: "+ rs.getInt("availableCopies"));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}