import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

class Book{
     String title;
     String author;
     String genre;
     boolean isAvailable;

    public Book(String title, String author, String genre) {
        this.title = title;
        this.author = author;
        this.genre = genre;
        this.isAvailable = true;
    }
}

class Member{
    String memberName;
    List<Book> borrowBooks;

    public Member(String memberName) {
        this.memberName = memberName;
        this.borrowBooks = new ArrayList<>();
    }

    boolean borrowBook(Book book){
        if(borrowBooks.size() < 5 && book.isAvailable){
            borrowBooks.add(book);
            book.isAvailable = false;
            return true;
        }
        return false;
    }

    void returnBook(Book book){
        borrowBooks.remove(book);
        book.isAvailable = true;
    }

}

public class LibraryManagementSystem {

    static Scanner scanner = new Scanner(System.in);
    static  List<Book> books = new ArrayList<>();
    static  List<Member> members = new ArrayList<>();

    static Member loggedInMember = null;
    static final String adminName = "admin";
    static final String adminPassword = "password";

    public static void main(String[] args) {
        books.add(new Book("science", "john doe","educational"));
        books.add(new Book("social","jane smith", "educational"));

        boolean loop = true;

        while (loop){
            System.out.println("Enter Your Role (admin/user): ");
            String role = scanner.nextLine();
            if(role.equals("admin")){
                loginAsAdmin();
            }else if(role.equals("user")){
                loginAsUser();
            }else{
                System.out.println("Invalid role please try again");
            }
        }


    }

    private static void loginAsAdmin(){
        System.out.println("Enter Admin name :");
        String userName = scanner.nextLine();
        System.out.println("Enter Password");
        String password = scanner.nextLine();

        if(userName.equals(adminName) && password.equals(adminPassword)){
            System.out.println("Logging as admin");
            adminMenu();
        }else{
            System.out.println("Invalid Admin Credentials");
        }
    }

    private static void loginAsUser(){
        System.out.println("Enter User name");
        String username = scanner.nextLine();
        loggedInMember = findUserOrCreate(username);
        System.out.println("Logging as user");
        userMenu();
    }

    private static Member findUserOrCreate(String userName){
        for (Member member : members){
             if(member.memberName.equals(userName)){
                 return member;
             }
        }

        Member newMember = new Member(userName);
        members.add(newMember);
        return newMember;

    }

    public static void adminMenu(){
         boolean loop = true;
        while (loop){
            System.out.println("Library Management System");
            System.out.println("1. Add Book");
            System.out.println("2. update Book");
            System.out.println("3. Remove Book");
            System.out.println("4. Add member");
            System.out.println("5. Display All book");
            System.out.println("6. Display All Members");
            System.out.println("7. Exit");

            System.out.println("Enter your Choice");
            int n = scanner.nextInt();
            scanner.nextLine();

            switch (n){
                case 1: addBook(); break;
                case 2: updateBook(); break;
                case 3: removeBook(); break;
                case 4: addMember(); break;
                case 5: displayAllBook(); break;
                case 6: displayAllMember(); break;
                case 7: loop = false; break;
                default:
                    System.out.println("Invalid choice");
            }

        }

    }

    public static void userMenu(){
        boolean loop = true;
        while (loop) {
            System.out.println("Library Management System");
            System.out.println("1. Borrow Book");
            System.out.println("2. Return Book");
            System.out.println("3. Display All book");
            System.out.println("4. Display All Members");
            System.out.println("5. Exit");

            System.out.println("Enter your Choice");
            int n = scanner.nextInt();
            scanner.nextLine();

            switch (n){
                case 1: borrowBook(); break;
                case 2: returnBook(); break;
                case 3: displayAllBook(); break;
                case 4: displayAllMember(); break;
                case 5: loop = false; break;
                default:
                    System.out.println("Invalid choice");
            }

        }
    }

    public static void addBook(){
        System.out.println("Enter book title");
        String title = scanner.nextLine();
        System.out.println("Enter author name");
        String authorName = scanner.nextLine();
        System.out.println("Enter genre");
        String genre = scanner.nextLine();
        books.add(new Book(title, authorName, genre));
        System.out.println("Book added Successfully");

    }

    public static void updateBook(){
        System.out.println("Enter book Title to update");
        String title = scanner.nextLine();

        Book book = findBookByTitle(title);
        if (book != null){
            System.out.println("Enter aurthor name");
            book.author = scanner.nextLine();
            System.out.println("Enter genre");
            book.genre = scanner.nextLine();
        }else{
            System.out.println("Book Not found");
        }
    }

    private static void removeBook(){
        System.out.println("Enter book Title to update");
        String title = scanner.nextLine();

        Book book = findBookByTitle(title);
        if (book != null){
            books.remove(book);
            System.out.println("Book Removed Successfully");
        }else{
            System.out.println("Book Not found");
        }

    }

    public static Book findBookByTitle(String title){
        for(Book book : books){
            if(book.title.equals(title)){
                return book;
            }
        }
        return null;
    }

    public static void addMember(){
        System.out.println("Enter member username");
        String name = scanner.nextLine();
        members.add(new Member(name));
        System.out.println("Member added successfully");
    }

     private static void borrowBook(){
         System.out.println("Enter book Title to Borrow");
         String title = scanner.nextLine();

         Book book = findBookByTitle(title);
         if(book != null && loggedInMember.borrowBook(book)){
             System.out.println("Book Borrow Successfully");
         }else{
             System.out.println("Book is either unavailable or borrow limit is over");
         }
     }

     private static void returnBook(){
         System.out.println("Enter book Title to return");
         String title = scanner.nextLine();

         Book book = findBookByTitle(title);
         if(book != null && !book.isAvailable){
             loggedInMember.returnBook(book);
             System.out.println("Book returned Successfully");
         }else{
             System.out.println("Book not found or it was borrowed");
         }
     }

    public static void displayAllBook(){
        if(books.isEmpty()){
            System.out.println("No book is available");
        }else {
            System.out.println("List of Books");
            for (Book book : books){
                System.out.println("Title" + book.title + "Author" + book.author + "genre" + book.genre + "available" + book.isAvailable);
            }
        }

    }

    public static void displayAllMember(){
        if(members.isEmpty()){
            System.out.println("No members found");
        }else{
            for (Member member : members){
                System.out.println("Member Name:" + member.memberName + "Borrowed Books" + member.borrowBooks.size());
            }
        }
    }

}