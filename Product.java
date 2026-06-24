public class Product implements Comparable {
    private String name;
    private int price;

    public Product(String name, int price) {
        this.name = name;
        this.price = price;
    }

    public String getName() { return name; }
    public int getPrice() { return price; }

    @Override
    public int compareTo(Object o) {
        if (o == null) return 1;
        if (!(o instanceof Product)) return 1;

        Product other = (Product) o;
        return Integer.compare(this.price, other.price);
    }

    @Override
    public String toString() {
        return name + " ($" + price + ")";
    }
}