package rest;

public class Menu {
    private int id;
    private String name;
    private double price;
    private String category;

    public Menu(int id, String name, double price, String category) {
        this.id = id;
        this.name = name;
        this.price = price;
        this.category = category;
    }

    public int getId() { return id; }
    public String getName() { return name; }
    public double getPrice() { return price; }
    public String getCategory() { return category; }

    public void setPrice(double price) {
        this.price = price;
    }

    @Override
    public String toString() {
        return "Menu [ID=" + id +
               ", Name=" + name +
               ", Price=" + price +
               ", Category=" + category + "]";
    }
}
