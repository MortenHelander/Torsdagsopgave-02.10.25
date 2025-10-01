import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        ArrayList<Customer> customers = new ArrayList<>();
        Customer customer = new Customer("Morten", "Helander", "mohel");
        Customer customer1 = new Customer("Olive", "Man", "olvman");
        Customer customer2 = new Customer("Jones", "Joe", "jojoe");
        Customer customer3 = new Customer("Mwafhias", "John", "mwajohn");
        customers.add(customer);
        customers.add(customer1);
        customers.add(customer2);
        customers.add(customer3);

        printCustomers(customers);
    }

    static void printCustomers(ArrayList<Customer> customers) {
        for (Customer e : customers) {
            System.out.println(e);
        }
    }


}



