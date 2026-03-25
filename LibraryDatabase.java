package assignment;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;     // NEW
import java.util.ArrayList;
import java.util.List;

public class LibraryDatabase {

private Connection connection;

public LibraryDatabase() {

    String dbUrl = "jdbc:mysql://localhost:3306/library_management";
    String dbUser = "root";
    String dbPassword = "ROOT";

    try {

        Class.forName("com.mysql.cj.jdbc.Driver");
        connection = DriverManager.getConnection(dbUrl, dbUser, dbPassword);

        System.out.println("Database connected successfully!");

    } catch (ClassNotFoundException e) {

        System.out.println("MySQL Driver not found.");
        e.printStackTrace();

    } catch (SQLException e) {

        System.out.println("Database connection failed.");
        e.printStackTrace();
    }
}

 // ADD BOOK
public void addBook(Book book) {

    String sql = "INSERT INTO books (title, author, isbn, publicationYear, genre) VALUES (?, ?, ?, ?, ?)";

    try (PreparedStatement ps = connection.prepareStatement(sql)) {

        ps.setString(1, book.getTitle());
        ps.setString(2, book.getAuthor());
        ps.setString(3, book.getIsbn());
        ps.setInt(4, book.getPublicationYear());
        ps.setString(5, book.getGenre());

        ps.executeUpdate();

        System.out.println("Book added successfully!");

    } catch (SQLException e) {
        e.printStackTrace();
    }
}

 // EDIT BOOK
public void editBook(String isbn, Book updatedBook) {

    String sql = "UPDATE books SET title=?, author=?, publicationYear=?, genre=? WHERE isbn=?";

    try (PreparedStatement ps = connection.prepareStatement(sql)) {

        ps.setString(1, updatedBook.getTitle());
        ps.setString(2, updatedBook.getAuthor());
        ps.setInt(3, updatedBook.getPublicationYear());
        ps.setString(4, updatedBook.getGenre());
        ps.setString(5, isbn);

        ps.executeUpdate();

        System.out.println("Book updated successfully!");

    } catch (SQLException e) {
        e.printStackTrace();
    }
}

 // DISPLAY ALL BOOKS
public List<Book> getAllBooks() {

    List<Book> books = new ArrayList<>();

    String sql = "SELECT * FROM books";

    try (PreparedStatement ps = connection.prepareStatement(sql);
         ResultSet rs = ps.executeQuery()) {

        while (rs.next()) {

            Book book = new Book();

            book.setTitle(rs.getString("title"));
            book.setAuthor(rs.getString("author"));
            book.setIsbn(rs.getString("isbn"));
            book.setPublicationYear(rs.getInt("publicationYear"));
            book.setGenre(rs.getString("genre"));

            books.add(book);
        }

    } catch (SQLException e) {
        e.printStackTrace();
    }

    return books;
}

 // DELETE BOOK
public void deleteBook(String isbn) {

    String sql = "DELETE FROM books WHERE isbn=?";

    try (PreparedStatement ps = connection.prepareStatement(sql)) {

        ps.setString(1, isbn);
        ps.executeUpdate();

        System.out.println("Book deleted successfully!");

    } catch (SQLException e) {
        e.printStackTrace();
    }
}

 //  SEARCH BOOK
public void searchBook(String isbn) {

    String sql = "SELECT * FROM books WHERE isbn=?";

    try (PreparedStatement ps = connection.prepareStatement(sql)) {

        ps.setString(1, isbn);

        ResultSet rs = ps.executeQuery();

        if (rs.next()) {

            System.out.println("Title: " + rs.getString("title"));
            System.out.println("Author: " + rs.getString("author"));
            System.out.println("ISBN: " + rs.getString("isbn"));
            System.out.println("Year: " + rs.getInt("publicationYear"));
            System.out.println("Genre: " + rs.getString("genre"));

        } else {

            System.out.println("Book not found!");

        }

    } catch (SQLException e) {
        e.printStackTrace();
    }
}

 //  COUNT TOTAL BOOKS
public void countBooks() {

    String sql = "SELECT COUNT(*) FROM books";

    try (Statement stmt = connection.createStatement();
         ResultSet rs = stmt.executeQuery(sql)) {

        if (rs.next()) {

            System.out.println("Total Books in Library: " + rs.getInt(1));

        }

    } catch (SQLException e) {
        e.printStackTrace();
    }
}

 //  SORT BOOKS BY TITLE
public void sortBooks() {

    String sql = "SELECT * FROM books ORDER BY title";

    try (Statement stmt = connection.createStatement();
         ResultSet rs = stmt.executeQuery(sql)) {

        while (rs.next()) {

            System.out.println("Title: " + rs.getString("title"));
            System.out.println("Author: " + rs.getString("author"));
            System.out.println("ISBN: " + rs.getString("isbn"));
            System.out.println("Year: " + rs.getInt("publicationYear"));
            System.out.println("Genre: " + rs.getString("genre"));
            System.out.println("------------------------");

        }

    } catch (SQLException e) {
        e.printStackTrace();
    }
}

 // CLOSE CONNECTION
public void closeConnection() {

    try {

        if (connection != null) {

            connection.close();
            System.out.println("Database connection closed.");

        }

    } catch (SQLException e) {
        e.printStackTrace();
    }
}

}