import java.time.LocalDate;

public class Loan {
  
  //Attributes
  private User user;
  private Book book;
  private LocalDate loanDate;
  private LocalDate returnDate;

  //Constructor
  public Loan(User user, Book book, LocalDate loanDate, LocalDate returnDate){
    this.user = user;
    this.book = book;
    this.loanDate = loanDate;
    this.returnDate = null;
  }

  //Getters
  public Book getBook(){
    return book;
  }

  public User getUser(){
    return user;
  }

  public LocalDate getLoanDate(){
    return loanDate;
  }

  public LocalDate getReturnDate(){
    return returnDate;
  }

  //Return book method
  public void returnBook(){
    this.returnDate = LocalDate.now();
  }
}
