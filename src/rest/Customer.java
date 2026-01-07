package rest;

public class Customer {
    private int id;
    private String name;
    private long phone;

    public Customer(int id, String name, long phone) {
        this.id = id;
        this.name = name;
        this.phone = phone;
    }

    public int getId() { return id; }
    public String getName() { return name; }
    public long getPhone() { return phone; }

    @Override
    public String toString() {
        return "Customer [ID=" + id +
               ", Name=" + name +
               ", Phone=" + phone + "]";
    }
}
