import java.util.ArrayList;

public class Customer {
    //1.a
    private String firstName;
    private String lastName;
    private String username;
    private int id;
    private static int counter=0;

    //1.b
    public Customer(String firstName, String lastName, String username) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.username = username;
        counter ++;
        id=counter;

    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    @Override
    public String toString() {
        return "First name: " + firstName + " last name: " + lastName + " username: " + username + " id: " + id;
    }


}
