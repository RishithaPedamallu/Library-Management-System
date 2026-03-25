package assignment;

import java.util.List;
import java.util.Scanner;

public class LibraryManagementApp {

    private LibraryDatabase libraryDB;

    public LibraryManagementApp() {
        libraryDB = new LibraryDatabase();
    }

    public void start() throws NotUniqueBookException, InvalidISBNException, BookNotFoundException {

        Scanner scanner = new Scanner(System.in);

        while (true) {

            System.out.println("\nLibrary Management System Menu:");
            System.out.println("1. Add a book");
            System.out.println("2. Display all books");
            System.out.println("3. Edit book details");
            System.out.println("4. Delete a book");
            System.out.println("5. Search book");
            System.out.println("6. Count total books");
            System.out.println("7. Sort books by title");
            System.out.println("8. Exit");

            System.out.print("Enter your choice: ");
            int choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {

                case 1:
                    // ADD BOOK
                    System.out.println("Enter the book details:");
                    Book newBook = new Book();

                    System.out.print("Title: ");
                    newBook.setTitle(scanner.nextLine());

                    System.out.print("Author: ");
                    newBook.setAuthor(scanner.nextLine());

                    System.out.print("ISBN: ");
                    newBook.setIsbn(scanner.nextLine());

                    System.out.print("Publication Year: ");
                    newBook.setPublicationYear(scanner.nextInt());
                    scanner.nextLine();

                    System.out.print("Genre: ");
                    newBook.setGenre(scanner.nextLine());

                    libraryDB.addBook(newBook);
                    break;

                case 2:
                    // DISPLAY BOOKS
                    List<Book> books = libraryDB.getAllBooks();

                    if (books.isEmpty()) {
                        System.out.println("Library is empty.");
                    } else {

                        System.out.println("\nList of Books:\n");

                        for (Book book : books) {

                            System.out.println("Title: " + book.getTitle());
                            System.out.println("Author: " + book.getAuthor());
                            System.out.println("ISBN: " + book.getIsbn());
                            System.out.println("Year: " + book.getPublicationYear());
                            System.out.println("Genre: " + book.getGenre());
                            System.out.println("---------------------------");
                        }
                    }
                    break;

                case 3:
                    // EDIT BOOK
                    System.out.print("Enter ISBN of book to edit: ");
                    String isbnToEdit = scanner.nextLine();

                    Book updatedBook = new Book();

                    System.out.print("New Title: ");
                    updatedBook.setTitle(scanner.nextLine());

                    System.out.print("New Author: ");
                    updatedBook.setAuthor(scanner.nextLine());

                    System.out.print("New Publication Year: ");
                    updatedBook.setPublicationYear(scanner.nextInt());
                    scanner.nextLine();

                    System.out.print("New Genre: ");
                    updatedBook.setGenre(scanner.nextLine());

                    libraryDB.editBook(isbnToEdit, updatedBook);
                    break;

                case 4:
                    // DELETE BOOK
                    System.out.print("Enter ISBN to delete: ");
                    String isbnToDelete = scanner.nextLine();

                    libraryDB.deleteBook(isbnToDelete);
                    break;

                case 5:
                    // SEARCH BOOK
                    System.out.print("Enter ISBN to search: ");
                    String searchIsbn = scanner.nextLine();

                    libraryDB.searchBook(searchIsbn);
                    break;

                case 6:
                    // COUNT BOOKS
                    libraryDB.countBooks();
                    break;

                case 7:
                    // SORT BOOKS
                    libraryDB.sortBooks();
                    break;

                case 8:
                    // EXIT
                    libraryDB.closeConnection();
                    System.out.println("Exiting program...");
                    scanner.close();
                    return;

                default:
                    System.out.println("Invalid choice. Try again.");
            }
        }
    }

    public static void main(String[] args) {

        LibraryManagementApp app = new LibraryManagementApp();

        try {
            app.start();

        } catch (NotUniqueBookException e) {

            System.out.println("Error: " + e.getMessage());

        } catch (InvalidISBNException e) {

            System.out.println("Error: " + e.getMessage());

        } catch (BookNotFoundException e) {

            System.out.println("Error: " + e.getMessage());
        }
    }
}