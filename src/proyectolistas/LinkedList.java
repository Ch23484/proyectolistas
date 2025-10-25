package proyectolistas;

public class LinkedList<T> {
    private Node<T> head;
    private Node<T> tail;
    private boolean isDoubly;
    private boolean isCircular;

    public LinkedList(boolean isDoubly, boolean isCircular) {
        this.head = null;
        this.tail = null;
        this.isDoubly = isDoubly;
        this.isCircular = isCircular;
    }

    public void insert(T data) {
        Node<T> newNode = new Node<>(data);
        if (head == null) {
            head = tail = newNode;
            if (isCircular) tail.next = head;
        } else {
            tail.next = newNode;
            if (isDoubly) newNode.prev = tail;
            tail = newNode;
            if (isCircular) tail.next = head;
        }
    }

    public void delete(T data) {
        if (head == null) return;
        Node<T> current = head;
        Node<T> previous = null;

        do {
            if (current.data.equals(data)) {
                if (previous == null) {
                    head = head.next;
                    if (isCircular) tail.next = head;
                    if (isDoubly && head != null) head.prev = null;
                } else {
                    previous.next = current.next;
                    if (isDoubly && current.next != null)
                        current.next.prev = previous;
                    if (current == tail) tail = previous;
                    if (isCircular) tail.next = head;
                }
                return;
            }
            previous = current;
            current = current.next;
        } while (isCircular ? current != head : current != null);
    }

    public boolean search(T data) {
        if (head == null) return false;
        Node<T> current = head;
        do {
            if (current.data.equals(data)) return true;
            current = current.next;
        } while (isCircular ? current != head : current != null);
        return false;
    }

    public void display() {
        if (head == null) {
            System.out.println("La lista está vacía.");
            return;
        }
        Node<T> current = head;
        do {
            System.out.print(current.data + " ");
            current = current.next;
        } while (isCircular ? current != head : current != null);
        System.out.println();
    }
}
