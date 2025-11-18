import java.util.*;

public class SimpleLibrary {
    
    static class Book {
        int id;
        String title;
        boolean isAvailable;

        Book(int id, String title) {
            this.id = id;
            this.title = title;
            this.isAvailable = true;
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Book> books = new ArrayList<>();
        int choice;

        while (true) {
            System.out.println("\n--- SIMPLE LIBRARY BOOK MANAGEMENT ---");
            System.out.println("1. Add Book");
            System.out.println("2. View Books");
            System.out.println("3. Borrow Book");
            System.out.println("4. Return Book");
            System.out.println("5. Exit");
            System.out.print("Enter choice: ");
            choice = sc.nextInt();

            switch (choice) {

                case 1:
                    System.out.print("Enter Book ID: ");
                    int id = sc.nextInt();
                    sc.nextLine(); // consume newline
                    System.out.print("Enter Book Title: ");
                    String title = sc.nextLine();
                    books.add(new Book(id, title));
                    System.out.println("Book Added!");
                    break;

                case 2:
                    if (books.isEmpty()) {
                        System.out.println("No books available.");
                    } else {
                        System.out.println("\n--- Book List ---");
                        for (Book b : books) {
                            System.out.println("ID: " + b.id +
                                    " | Title: " + b.title +
                                    " | Status: " + (b.isAvailable ? "Available" : "Borrowed"));
                        }
                    }
                    break;

                case 3:
                    System.out.print("Enter Book ID to Borrow: ");
                    int bid = sc.nextInt();
                    boolean foundBorrow = false;

                    for (Book b : books) {
                        if (b.id == bid) {
                            foundBorrow = true;
                            if (b.isAvailable) {
                                b.isAvailable = false;
                                System.out.println("Book Borrowed Successfully!");
                            } else {
                                System.out.println("Book is already borrowed!");
                            }
                        }
                    }
                    if (!foundBorrow) System.out.println("Book Not Found!");
                    break;

                case 4:
                    System.out.print("Enter Book ID to Return: ");
                    int rid = sc.nextInt();
                    boolean foundReturn = false;

                    for (Book b : books) {
                        if (b.id == rid) {
                            foundReturn = true;
                            if (!b.isAvailable) {
                                b.isAvailable = true;
                                System.out.println("Book Returned Successfully!");
                            } else {
                                System.out.println("This book was not borrowed.");
                            }
                        }
                    }
                    if (!foundReturn) System.out.println("Book Not Found!");
                    break;

                case 5:
                    System.out.println("Exiting... Thank you!");
                    sc.close();
                    return;

                default:
                    System.out.println("Invalid Choice!");
            }
        }
    }
}
