import java.util.ArrayList;

public class LibraryManager {
    private ArrayList<Book> books = new ArrayList<>();
    public void addBook(Book book){
        books.add(book);
        System.out.println("Book added: " + book.getTitle());

    }
    public void viewAllBooks(){
        if(books.isEmpty()){
            System.out.println("No books in library.");
            return;
        }
        System.out.println("\n=====All Books=======");
        for(int i = 0; i < books.size(); i++){
            System.out.println((i + 1) + ". " + books.get(i));
        }
    }
    public void SearchBook(String title){
        boolean found = false;
        for(Book b : books){
            if(b.getTitle().equalsIgnoreCase(title)){
                System.out.println("Found " + b);
                found = true;
                break;
            }
        }
        if(!found) System.out.println("Book not found: " + title);
    }
    public void removeBook(String title){
        boolean removed = false;
        for(int i = 0 ;i<books.size();i++){
            if (books.get(i).getTitle().equalsIgnoreCase(title)) {
                System.out.println("removed" + books.get(i));
                books.remove(i);
                removed = true;
                break;
                
            }
        }
        if (!removed) System.out.println("Book not found " + title);

    }
    public int totalBooks(){
        return books.size();
    }
}