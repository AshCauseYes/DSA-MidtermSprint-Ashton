public class TaskList {
    public Node head;
    public Node tail;
    public int size;

    public void createSingleLinkedList(Task nodeValue) {
        Node node = new Node();
        node.next = null;
        node.value = nodeValue;
        head = node;
        tail = node;
        size = 1;
    }

    public void insertIntoList(Task nodeValue) {
        if (head == null) {
            createSingleLinkedList(nodeValue);
        }
        else {
            Node node = new Node();
            node.value = nodeValue;
            node.next = null;
            tail.next = node;
            tail = node;
            size++;
        }
    }

    public void displayList() {
        if (head == null) {
            System.out.println("No tasks!");
        }
        else {
            Node tempNode = head;
            for (int i = 0; i < size; i++) {
                System.out.print((i + 1) + ": ");
                System.out.println(tempNode.value);
                tempNode = tempNode.next;
            }
        }
    }

    public Node nodeAtIndex(int index) {
        if (head == null) {
            System.out.println("No tasks!");
            return null;
        }
        Node tempNode = head;
        for (int i = 0; i < index; i++) {
            tempNode = tempNode.next;
        }
        return tempNode;
    }



}
