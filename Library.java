import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class Library {

  //Attributes
  private String name;
  private List<Book> books = new ArrayList<>();
  private List<User> users = new ArrayList<>();
  private List<Loan> loans = new ArrayList<>();
  

  //Constructor
  public Library(String name){
    this.name = name;
  }


  //Library methods
  public void addBook(Book book){
    books.add(book);
    // System.out.println("Book added successfully: " + book.getTitle());
  }

  public Book findBookByTitle(String title){
    for (Book book: books){
      if (book.getTitle().equalsIgnoreCase(title)){
        return book;
      }
    }
    return null;
  }

  public void listAvailableBooks(){
    System.out.println("----- Available books in the library: -----");
    System.out.println();
    for(Book book: books){
      if (book.getIsAvailable()) {
        System.out.println("- " + book.getTitle() + " by " + book.getAuthor());
      }
    }
  }


  //User methods
  public void registerUser(String name, String email){

    if (name == null || name.trim().isEmpty() || email == null || email.trim().isEmpty()){
      System.out.println("Name or email cannot be empty");
        return;
    } else if (findUserByEmail(email) != null){
      System.out.println("User already registered with this email.");
      return;
    } else {
      users.add(new User(name, email));
    }
  }

  public User findUserByEmail(String email){
    for(User user : users){
      if (user.getEmail().equalsIgnoreCase(email)) {
        return user;
      }
    }
    return null;
  }

  public void listUser(){
    System.out.println("----- Registered users in the library: -----");
    System.out.println();
    for (User user : users){
      System.out.println("| User name: " + user.getName() + " | User email: " + user.getEmail() + " | User ID: " + user.getUserID() + " |");
    }
  }


  //Loan methods
  public boolean borrowBook(String email, String title){

    Book book = findBookByTitle(title);
    if (book == null) {
      System.out.println("Book not found.");
      return false;
    }
    if (!book.getIsAvailable()) {
      System.out.println("Book is not available.");
      return false;
    }

    User user = findUserByEmail(email);
    if (user == null) {
      System.out.println("User not found.");
      return false;
    }

    loans.add(new Loan(user, book, LocalDate.now(), null));
    book.setIsAvailable(false);
    System.out.println("Book borrowed successfully: " + book.getTitle() + " by " + book.getAuthor());
    return true;
  }

  public boolean returnBook(String email, String title){
    
    Book book = findBookByTitle(title);
    if (book == null) {

      System.out.println("Book not found.");
      return false;
    }

    User user = findUserByEmail(email);
    if (user == null) {

      System.out.println("User not found.");
      return false;
    }

    for(Loan loan : loans){

      if(loan.getBook().equals(book) && loan.getUser().equals(user) && loan.getReturnDate() == null){
        loan.returnBook();
        book.setIsAvailable(true);
        System.out.println("Book returned successfully!");
        return true;
      }

    }
    System.out.println("Loan not found.");
    return false;
  }

  public void listLoans(){
    System.out.println("----- Current loans in the library: -----");
    System.out.println();
    for(Loan loan : loans){
      if(loan.getReturnDate() == null){
        System.out.println("| User name: " + loan.getUser().getName() + " | Book title: " + loan.getBook().getTitle() + " | Loan date: " + loan.getLoanDate() + " |");
      } else {
        System.out.println("There are no current loans in the library.");
      }
    };
  }

}