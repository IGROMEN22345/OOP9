import java.util.Comparator;

public class ProductNameComparator implements Comparator {
    @Override
    public int compare(Object o1, Object o2) {
        if (o1 instanceof Product && o2 instanceof Product) {
            Product p1 = (Product) o1;
            Product p2 = (Product) o2;
            return p1.getName().compareTo(p2.getName());
        }
        return 0;
    }
}