class Node {
    Product data;
    Node next;
    Node prev;

    public Node(Product data) {
        this.data = data;
    }
}

public class MyLinkedList implements Comparable {
    private Node head;
    private Node tail;
    private int size;

    public void addLast(Product data) {
        Node newNode = new Node(data);
        if (head == null) {
            head = newNode;
            tail = newNode;
        } else {
            tail.next = newNode;
            newNode.prev = tail;
            tail = newNode;
        }
        size++;
    }

    public int getSize() { return size; }

    public void sort() {
        if (size < 2) return;

        boolean swapped;
        do {
            swapped = false;
            Node current = head;
            while (current != null && current.next != null) {
                if (current.data.compareTo(current.next.data) > 0) {
                    Product temp = current.data;
                    current.data = current.next.data;
                    current.next.data = temp;
                    swapped = true;
                }
                current = current.next;
            }
        } while (swapped);
    }

    public void sort(java.util.Comparator comparator) {
        if (size < 2) return;

        boolean swapped;
        do {
            swapped = false;
            Node current = head;
            while (current != null && current.next != null) {
                if (comparator.compare(current.data, current.next.data) > 0) {
                    Product temp = current.data;
                    current.data = current.next.data;
                    current.next.data = temp;
                    swapped = true;
                }
                current = current.next;
            }
        } while (swapped);
    }

    @Override
    public int compareTo(Object o) {
        if (o instanceof MyLinkedList) {
            MyLinkedList other = (MyLinkedList) o;
            return Integer.compare(this.size, other.size);
        }
        return 0;
    }

    public void printList() {
        Node current = head;
        while (current != null) {
            System.out.print(current.data + " ");
            current = current.next;
        }
        System.out.println();
    }
}