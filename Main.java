public class Main {
    public static void main(String[] args) {
        System.out.println("=== Демонстрація Comparable та Comparator для LinkedList ===");

        MyLinkedList list1 = new MyLinkedList();
        list1.addLast(new Product("Laptop", 1200));
        list1.addLast(new Product("Phone", 800));
        list1.addLast(new Product("An item (Mug)", 15));
        list1.addLast(new Product("Smartwatch", 250));

        System.out.println("\nОригінальний список 1:");
        list1.printList();

        list1.sort();
        System.out.println("Список 1 після sort() (за ціною від меншої до більшої):");
        list1.printList();

        list1.sort(new ProductNameComparator());
        System.out.println("Список 1 після sort(Comparator) (за назвою по алфавіту):");
        list1.printList();

        MyLinkedList list2 = new MyLinkedList();
        list2.addLast(new Product("Tablet", 500));
        list2.addLast(new Product("Headphones", 100));

        System.out.println("\nСписок 2 (розмір " + list2.getSize() + "):");
        list2.printList();
        System.out.println("Список 1 (розмір " + list1.getSize() + "):");

        int comparison = list1.compareTo(list2);
        if (comparison > 0) {
            System.out.println("Результат порівняння: Список 1 більший за Список 2 за кількістю елементів.");
        } else if (comparison < 0) {
            System.out.println("Результат порівняння: Список 2 більший за Список 1.");
        } else {
            System.out.println("Результат порівняння: Списки рівні за розміром.");
        }
    }
}