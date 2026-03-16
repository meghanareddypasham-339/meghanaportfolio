package P1;

import java.util.Scanner;

class dllnode {
    int data;
    dllnode next;
    dllnode prev;
}

class dlloperations {

    dllnode head = null, tail = null, newnode, cnode, delnode;

    // Create List
    void createlist(Scanner sc) {
        String ch;
        do {
            newnode = new dllnode();
            System.out.print("Enter data: ");
            newnode.data = sc.nextInt();
            newnode.next = null;
            newnode.prev = null;

            if (head == null) {
                head = tail = newnode;
            } else {
                tail.next = newnode;
                newnode.prev = tail;
                tail = newnode;
            }

            System.out.print("Add another node? (y/Y): ");
            ch = sc.next();
        } while (ch.equalsIgnoreCase("Y"));
    }

    // Display Forward
    void display() {
        if (head == null) {
            System.out.println("List is empty");
            return;
        }
        cnode = head;
        while (cnode != null) {
            System.out.print(cnode.data + " <-> ");
            cnode = cnode.next;
        }
        System.out.println("NULL");
    }

    // Display Reverse
    void displayreverse() {
        if (tail == null) {
            System.out.println("List is empty");
            return;
        }
        cnode = tail;
        while (cnode != null) {
            System.out.print(cnode.data + " <-> ");
            cnode = cnode.prev;
        }
        System.out.println("NULL");
    }

    boolean isempty() {
        return head == null;
    }

    int countnodes() {
        int count = 0;
        cnode = head;
        while (cnode != null) {
            count++;
            cnode = cnode.next;
        }
        return count;
    }

    // Add at Beginning
    void addbegin(Scanner sc) {
        newnode = new dllnode();
        System.out.print("Enter data: ");
        newnode.data = sc.nextInt();

        if (isempty()) {
            head = tail = newnode;
        } else {
            newnode.next = head;
            head.prev = newnode;
            head = newnode;
        }
        System.out.println("Node added at beginning");
    }

    // Add at Last
    void addlast(Scanner sc) {
        newnode = new dllnode();
        System.out.print("Enter data: ");
        newnode.data = sc.nextInt();

        if (isempty()) {
            head = tail = newnode;
        } else {
            tail.next = newnode;
            newnode.prev = tail;
            tail = newnode;
        }
        System.out.println("Node added at last");
    }

    // Add at Middle
    void addmiddle(Scanner sc) {
        System.out.print("Enter position: ");
        int pos = sc.nextInt();

        if (pos < 1 || pos > countnodes() + 1) {
            System.out.println("Invalid position");
            return;
        }

        if (pos == 1) {
            addbegin(sc);
            return;
        }

        if (pos == countnodes() + 1) {
            addlast(sc);
            return;
        }

        newnode = new dllnode();
        System.out.print("Enter data: ");
        newnode.data = sc.nextInt();

        cnode = head;
        for (int i = 1; i < pos - 1; i++) {
            cnode = cnode.next;
        }

        newnode.next = cnode.next;
        newnode.prev = cnode;
        cnode.next.prev = newnode;
        cnode.next = newnode;

        System.out.println("Node added at position " + pos);
    }

    // Delete Beginning
    void deletebegin() {
        if (isempty()) {
            System.out.println("List is empty");
        } else if (head == tail) {
            System.out.println(head.data + " deleted");
            head = tail = null;
        } else {
            delnode = head;
            head = head.next;
            head.prev = null;
            System.out.println(delnode.data + " deleted");
        }
    }

    // Delete Last
    void deletelast() {
        if (isempty()) {
            System.out.println("List is empty");
        } else if (head == tail) {
            System.out.println(tail.data + " deleted");
            head = tail = null;
        } else {
            delnode = tail;
            tail = tail.prev;
            tail.next = null;
            System.out.println(delnode.data + " deleted");
        }
    }

    // Delete Middle
    void deletemiddle(Scanner sc) {
        if (isempty()) {
            System.out.println("List is empty");
            return;
        }

        System.out.print("Enter position: ");
        int pos = sc.nextInt();

        if (pos < 1 || pos > countnodes()) {
            System.out.println("Invalid position");
            return;
        }

        if (pos == 1) {
            deletebegin();
            return;
        }

        if (pos == countnodes()) {
            deletelast();
            return;
        }

        cnode = head;
        for (int i = 1; i < pos - 1; i++) {
            cnode = cnode.next;
        }

        delnode = cnode.next;
        cnode.next = delnode.next;
        delnode.next.prev = cnode;

        System.out.println(delnode.data + " deleted");
    }

    // Search
    void search(Scanner sc) {
        if (isempty()) {
            System.out.println("List is empty");
            return;
        }

        System.out.print("Enter value to search: ");
        int key = sc.nextInt();

        cnode = head;
        while (cnode != null) {
            if (cnode.data == key) {
                System.out.println("Data found");
                return;
            }
            cnode = cnode.next;
        }
        System.out.println("Data not found");
    }

    // Update
    void update(Scanner sc) {
        if (isempty()) {
            System.out.println("List is empty");
            return;
        }

        System.out.print("Enter value to update: ");
        int key = sc.nextInt();

        cnode = head;
        while (cnode != null) {
            if (cnode.data == key) {
                System.out.print("Enter new value: ");
                cnode.data = sc.nextInt();
                System.out.println("Data updated");
                return;
            }
            cnode = cnode.next;
        }
        System.out.println("Data not found");
    }

    int findSum() {
        int sum = 0;
        cnode = head;
        while (cnode != null) {
            sum += cnode.data;
            cnode = cnode.next;
        }
        return sum;
    }

    void findaverage() {
        if (isempty()) {
            System.out.println("List is empty");
            return;
        }
        System.out.println("Average: " + (findSum() / countnodes()));
    }

    void findmin() {
        if (isempty()) {
            System.out.println("List is empty");
            return;
        }

        int min = head.data;
        cnode = head;
        while (cnode != null) {
            if (cnode.data < min)
                min = cnode.data;
            cnode = cnode.next;
        }
        System.out.println("Min value: " + min);
    }

    void findmax() {
        if (isempty()) {
            System.out.println("List is empty");
            return;
        }

        int max = head.data;
        cnode = head;
        while (cnode != null) {
            if (cnode.data > max)
                max = cnode.data;
            cnode = cnode.next;
        }
        System.out.println("Max value: " + max);
    }
}

public class doublelinkedlist {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        dlloperations obj = new dlloperations();
        int choice;

        do {
            System.out.println("\n----- MENU -----");
            System.out.println("1. Create List");
            System.out.println("2. Add at Beginning");
            System.out.println("3. Add at Last");
            System.out.println("4. Add at Middle");
            System.out.println("5. Delete at Beginning");
            System.out.println("6. Delete at Last");
            System.out.println("7. Delete at Middle");
            System.out.println("8. Search");
            System.out.println("9. Update");
            System.out.println("10. Find Min");
            System.out.println("11. Find Max");
            System.out.println("12. Find Sum");
            System.out.println("13. Find Average");
            System.out.println("14. Display");
            System.out.println("15. Display Reverse");
            System.out.println("16. Count Nodes");
            System.out.println("17. Exit");

            System.out.print("Enter choice: ");
            choice = sc.nextInt();

            switch (choice) {
                case 1: obj.createlist(sc); break;
                case 2: obj.addbegin(sc); break;
                case 3: obj.addlast(sc); break;
                case 4: obj.addmiddle(sc); break;
                case 5: obj.deletebegin(); break;
                case 6: obj.deletelast(); break;
                case 7: obj.deletemiddle(sc); break;
                case 8: obj.search(sc); break;
                case 9: obj.update(sc); break;
                case 10: obj.findmin(); break;
                case 11: obj.findmax(); break;
                case 12: System.out.println("Sum = " + obj.findSum()); break;
                case 13: obj.findaverage(); break;
                case 14: obj.display(); break;
                case 15: obj.displayreverse(); break;
                case 16: System.out.println("Total nodes = " + obj.countnodes()); break;
                case 17: System.out.println("Program Ended"); break;
                default: System.out.println("Invalid choice");
            }

        } while (choice != 17);

        sc.close();
    }
}
