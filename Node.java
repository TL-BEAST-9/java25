import java.util.Scanner;

class Node {
    int data;
    Node next;

    Node(int data) {
        this.data = data;
        this.next = null;
    }
}

class SinglyLinkedList {
    Node head;

    // Insert node at first
    void insertAtFirst(int data) {
        Node newNode = new Node(data);
        newNode.next = head;
        head = newNode;
    }

    // Insert node at a specific position (0-based index)
    void insertAtPosition(int data, int position) {
        if (position < 0) {
            System.out.println("Invalid position.");
            return;
        }
        if (position == 0) {
            insertAtFirst(data);
            return;
        }
        Node newNode = new Node(data);
        Node temp = head;
        int current = 0;
        while (temp != null && current < position - 1) {
            temp = temp.next;
            current++;
        }
        if (temp == null) {
            System.out.println("Position out of bounds. Inserting at last position.");
            if (head == null) {
                head = newNode;
            } else {
                temp = head;
                while (temp.next != null) {
                    temp = temp.next;
                }
                temp.next = newNode;
            }
            return;
        }
        newNode.next = temp.next;
        temp.next = newNode;
    }

    void printList() {
        Node temp = head;
        while(temp!=null){
            System.out.println(temp.data + " ");
            temp = temp.next;
        }
        System.out.println();
    }

    boolean search(int key){
        Node temp = head;
        while(temp != null){
            if(temp.data == key)return true;
            temp=temp.next;
        }
        return false;
    }

    void delete(int key) {
        if (head == null) return;
        if (head.data == key) {
            head = head.next;
            return;
        }
        Node temp = head;
        while (temp.next != null && temp.next.data != key) {
            temp = temp.next;
        }
        if (temp.next != null) {
            temp.next = temp.next.next;
        }
    }

    int size() {
        int count = 0;
        Node temp = head;
        while (temp != null) {
            count++;
            temp = temp.next;
        }
        return count;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        SinglyLinkedList list = new SinglyLinkedList();
        int choice = -1;
        while (choice != 0) {
            System.out.println("\nMenu:");
            System.out.println("1. Insert element at first");
            System.out.println("2. Insert element at specific position");
            System.out.println("3. Print list");
            System.out.println("4. Search element");
            System.out.println("5. Delete element");
            System.out.println("6. Get size");
            System.out.println("0. Exit");
            System.out.print("Enter your choice: ");
            choice = scanner.nextInt();
            switch (choice) {
                case 1:
                    System.out.print("Enter element to insert at first: ");
                    int data = scanner.nextInt();
                    list.insertAtFirst(data);
                    System.out.println(data + " inserted at first.");
                    break;
                case 2:
                    System.out.print("Enter element to insert: ");
                    int dataPos = scanner.nextInt();
                    System.out.print("Enter position (0-based index): ");
                    int pos = scanner.nextInt();
                    list.insertAtPosition(dataPos, pos);
                    System.out.println(dataPos + " inserted at position " + pos + ".");
                    break;
                case 3:
                    System.out.print("List: ");
                    list.printList();
                    break;
                case 4:
                    System.out.print("Enter element to search: ");
                    int key = scanner.nextInt();
                    boolean found = list.search(key);
                    System.out.println("List contains " + key + "? " + found);
                    break;
                case 5:
                    System.out.print("Enter element to delete: ");
                    int del = scanner.nextInt();
                    list.delete(del);
                    System.out.println(del + " deleted (if present).");
                    break;
                case 6:
                    System.out.println("Size of list: " + list.size());
                    break;
                case 0:
                    System.out.println("Exiting.");
                    break;
                default:
                    System.out.println("Invalid choice!");
            }
        }
        scanner.close();
    }
}