import java.util.InputMismatchException;

public class DoublyLinkedList {

    private class DoubleNode {
        char item;
        DoubleNode prev;
        DoubleNode next;

        DoubleNode(char data) {
            this.item = data;
            this.prev = null;
            this.next = null;
        }
    }

    private DoubleNode head;
    private DoubleNode tail;

    DoublyLinkedList() {
        this.head = null;
        this.tail = null;
    }

    // print method
    public String toString() {
        String result = "";
        DoubleNode current = head;

        while(current != null) {
            result += current.item;
            if (current.next != null) {
                result += " <-> ";
            }
            current = current.next;
        }

        return result;
    }

    public boolean isEmpty() {
        return head == null;
    }

    // insert at beginning
    public void insertAtBeginning(char data) {
        DoubleNode newItem = new DoubleNode(data);
        if (isEmpty()) {
            head = tail = newItem;
        }
        else {
            newItem.next = head;
            head.prev = newItem;
            head = newItem;
        }
    }

    // insert at end
    public void insertAtEnd(char data) {
        DoubleNode newItem = new DoubleNode(data);
        if (isEmpty()) {
            head = tail = newItem;
        }
        else {
            newItem.prev = tail;
            tail.next = newItem;
            tail = newItem;
        }
    }

    // remove from beginning
    public void removeFromBeginning() {
        if (isEmpty()) {
            throw new IllegalStateException("list is empty, didnt remove");
        }
        else if (head == tail) {
            head = tail = null;
        }
        else {
            head = head.next; // moving the head up by 1
            head.prev = null;
        }

    }

    // remove from end
    public void removeFromEnd() {
        if (isEmpty()) {
            throw new IllegalStateException("list is empty, didnt remove");
        }
        else if (head == tail) {
            head = tail = null;
        }
        else {
            tail = tail.prev;
            tail.next = null;
        }
    }

    // helper method to find node if exists
    public boolean doesNodeExist(char index) {
        DoubleNode current = head;
        while (current != null) {
            if (current.item == index) {
                return true;
            }
            current = current.next;
        }
        return false;
    }

    // insert before given node
    public void insertBeforeNode(char data, char query) {
        DoubleNode newItem = new DoubleNode(data);
        if (isEmpty()) {
            head = tail = newItem;
            return;
        }
        else if (!doesNodeExist(query)) {
            insertAtEnd(data);
            return;
        }
        else {
            DoubleNode current = head;
            while(current != null) {
                if (current.item == query) {
                    if (current == head) {
                        insertAtBeginning(data);
                    }
                    else {
                        newItem.next = current;
                        newItem.prev = current.prev;
                        current.prev.next = newItem;
                        current.prev = newItem;
                    }
                    return;
                }
                current = current.next;
            } // end of loop (ignore this comment)
        }

    }

    // insert after given node
    public void insertAfterNode(char data, char query) {
        DoubleNode newItem = new DoubleNode(data);
        if (isEmpty()) {
            head = tail = newItem;
            return;
        }
        else if (!doesNodeExist(query)) {
            insertAtEnd(data);
            return;
        }
        else {
            DoubleNode current = head;
            while (current != null) {
                if (current.item == query) {
                    newItem.prev = current;
                    newItem.next = current.next;

                    if (current.next != null) {
                        current.next.prev = newItem;
                    }
                    else {
                        tail = newItem;
                    }

                    current.next = newItem;
                    return;
                }
                current = current.next;
            }
        }
    }

    // remove a given node
    public void removeGivenNode(char query) {
        DoubleNode current = head;

        while (current != null) {
            if (current.item == query) {
                if (current == head && current == tail) {
                    head = tail = null;
                }
                else if (current == head) {
                    head = head.next;
                    head.prev = null;
                }
                else if (current == tail) {
                    tail = tail.prev;
                    tail.next = null;
                }
                else {
                    current.prev.next = current.next;
                    current.next.prev = current.prev;
                }
                return;

            }
            current = current.next;
        }
        System.out.println("Nothing was removed");
    }

    // move to front
    public void moveToFront(char query) {
        DoubleNode current = head;

        while (current != null) {
            if (current.item == query) {
                 if (current == head) {
                     System.out.println("nothing was moved.");
                     return;
                }
                 if (current == tail) {
                     tail = tail.prev;
                     tail.next = null;
                }
                 else {
                     current.prev.next = current.next;
                     current.next.prev = current.prev;
                }

                 current.next = head;
                 current.prev = null;
                 head.prev = current;
                 head = current;
                 return;

            }
            current = current.next;
        }
        System.out.println("nothing found, nothing moved");
    }

    // move to end
    public void moveToEnd(char query) {
        DoubleNode current = head;

        while (current != null) {
            if (current.item == query) {
                if (current == tail) {
                    System.out.println("nothing was moved.");
                    return;
                }
                if (current == head) {
                    head = head.next;
                    head.prev = null;
                } else {
                    current.prev.next = current.next;
                    current.next.prev = current.prev;
                }

                current.prev = tail;
                current.next = null;
                tail.next = current;
                tail = current;
                return;
            }
            current = current.next;
        }
        System.out.println("Node not found, nothing moved");
    }

}
