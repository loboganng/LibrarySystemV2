import java.util.concurrent.atomic.AtomicInteger;

public class User {

  //Attributes
  private static final AtomicInteger userID = new AtomicInteger(1);
  private String name;
  private String email;

  public User(String name, String email){
    this.name = name;
    this.email = email;
    userID.getAndIncrement();
  }

  //Getters
  public String getName(){
    return name;
  }

  public String getEmail(){
    return email;
  }

  public AtomicInteger getUserID(){
    return userID;
  }

}
