package rest;

import java.util.HashMap;
import java.util.Map;

public class CustomerService {

    private Map<Integer, Customer> customerMap = new HashMap<>();

    public void addCustomer(Customer customer) {
        if (customerMap.containsKey(customer.getId())) {
            throw new DuplicateEntryException("Customer ID already exists");
        }
        customerMap.put(customer.getId(), customer);
        System.out.println("Customer added successfully");
    }

    public void viewCustomers() {
        if (customerMap.isEmpty()) {
            System.out.println("No customers found");
            return;
        }
        customerMap.values().forEach(System.out::println);
    }
}
