import java.util.Scanner;

public class main {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        LibraryManager library = new LibraryManager();
        boolean running = true;
        while (running){
            System.out.println("\n============LIBRARY MENU");
            System.out.println("1. Add Book");
            System.out.println("2. View All Books");
            System.out.println("3. Search Book");
            System.out.println("4. Remove Book");
            System.out.println("5. Exit");
            System.out.println("Choose: ");
            int choice = sc.nextInt();
            sc.nextLine();
            switch (choice) {
                case 1:
                    System.out.println("Title: ");
                    String title = sc.nextLine();
                    System.out.println("Author: ");
                    String author = sc.nextLine();
                    System.out.println("Year: ");
                    int year = sc.nextInt();
                    sc.nextLine();
                    library.addBook(new Book(title,author,year));
                    break;
                    case 2: 
                    library.viewAllBooks();
                    System.out.println("Total books: " + library.totalBooks());
                    break;
                    case 3:
                        System.out.println("Enter title to search: ");
                        library.SearchBook(sc.nextLine());
                        break;

                        case 4:
                            System.out.println("Enter tite to remove: ");
                            library.removeBook(sc.nextLine());
                            break;
                            default:
                                System.out.println("Invalid  choice!");
            
            }
        }
        sc.close();
    }
}