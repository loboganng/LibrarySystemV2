import java.time.LocalDate;
import java.util.Scanner;

public class LibrarySystem {

  // Methods
  private static int option;

  public static void displayMenu(){
    System.out.println();
    System.out.println("---------------------------------------------");
    System.out.println("Welcome to UVV library system!");
    System.out.println("---------------------------------------------");
    System.out.println();
    System.out.println("1. Register a new user");
    System.out.println("2. Display available books");
    System.out.println("3. Borrow a book");
    System.out.println("4. Return a book");
    System.out.println("5. List current loans");
    System.out.println("6. Exit");
    System.out.println("---------------------------------------------");
  }

  public static void main(String[] args){
    Scanner scanner = new Scanner(System.in);
    boolean response = true;

    //Create library instance
    Library library = new Library("UVV Library");

    //Add some books to the library
    library.addBook(new Book("The lord of the rings", "J. R. R. Tolkien"));
    library.addBook(new Book("Harrt Potter and the Sorcerer's Stone", "J. K. Rowling"));
    library.addBook(new Book("The great Gatsby", "F. Scott Fitzgerald"));
    library.addBook(new Book("To kill a mockingbird", "Harper Lee"));
    library.addBook(new Book("1984", "George Orwell"));


    //Creating and registering user instance
    library.registerUser("John Doe", "john.doe@uvv.br");
    library.registerUser("Jane Smith", "jane.smith@uvv.br");
    library.registerUser("Michael Jackson", "michael.jackson@uvv.br");


    //Loop to check for user response
    while (response) {

      displayMenu();
      // Validating user input for menu options
      try {
        option = scanner.nextInt();
        scanner.nextLine();
      } catch (Exception e) {
        System.out.println("Invalid input. Please enter a number between 1 and 6.");
        scanner.nextLine(); // Clear the invalid input
        continue;
      }
      

      switch (option) {

        // Validating user input for menu options
          
        case 1:
          System.out.println("You have selected to register a new user.");
          System.out.println();
          System.out.print("Insert your name: ");
          String name = scanner.nextLine();;
          System.out.print("Insert your email: ");
          String email = scanner.nextLine();
          System.out.println();

          System.out.println("~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~");
          System.out.println("User name: " + name);
          System.out.println("User ID: " + library.findUserByEmail(email).getUserID());
          System.out.println("~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~");
          break;

        case 2: //Listing available books
          System.out.println();
          System.out.println("~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~");
          library.listAvailableBooks();
          System.out.println("~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~");
          System.out.println();
          break;

        case 3: //Borrowing a book
          System.out.println();
          System.out.println("You have selected to borrow a book.");
          System.out.println();
          System.out.print("Insert the title of the book you want to borrow: ");
          String title = scanner.nextLine();
          System.out.print("Insert your email: ");
          String userEmail = scanner.nextLine();

          if (library.borrowBook(userEmail, title)) {
            System.out.println("~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~");
            System.out.println("Book borrowed successfully.");
            System.out.println("Book title: "+ title);
            System.out.println("User email: " + userEmail);
            System.out.println("Loan date: " + LocalDate.now());
            System.out.println("~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~");
            System.out.println();
          } else {
            System.out.println("Sorry, the book is not available or the user is not registered.");
            System.out.println();
          }
          break;

        case 4:// Returning a book
          System.out.println();
          System.out.println("You have selected to return a book.");
          System.out.println();
          System.out.print("Insert the title of the book you want to return: ");
          String returnTitle = scanner.nextLine();
          System.out.print("Insert your email: ");
          String returnEmail = scanner.nextLine();

          if (library.returnBook(returnEmail, returnTitle)) {
            System.out.println("~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~");
            System.out.println("Book returned sucessfully.");
            System.out.println("Book title: "+ returnTitle);
            System.out.println("User email: " + returnEmail);
            System.out.println("Return date: " + LocalDate.now());
            System.out.println("~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~");
            System.out.println();
          } else {
            System.out.println("Sorry, the book couldn't be returned. Check if the book title is correct and user is registered.");
            System.out.println();
          }
          break;

        case 5: //Listing current loans
          System.out.println();
          System.out.println("~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~");
          library.listLoans();
          System.out.println("~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~");
          System.out.println();
          break;

        case 6: //Exiting
          System.out.println("~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~");
          System.out.println("Exiting the system...");
          System.out.println("~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~");
          System.out.println();
          response = false;
          break;
      
        default:
          break;
      }

      //Ask user if they would like to continue
      System.out.println();
      System.out.print("Would you like to continue? (Y/N) ");
      String answer = scanner.nextLine();
      if (answer.equalsIgnoreCase("N")) {
        response = false;
      }
    }

    System.out.println();
    System.out.println("~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~");
    System.out.println("Thank you for using UVV library system, goodbye!");
    System.out.println("~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~");
    scanner.close();
  }
}
