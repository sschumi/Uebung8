package h2;

public class SimpleList {
    public Node head;

    public SimpleList(){
        Node h = new Node(Integer.MIN_VALUE);
        head = h;
    }
    public Node getFirst(){
        if (head.next != null){
            return head.next;
        }
        return null;
    }

    public Node getLast(){
        if (head.next == null){
            return null;
        }
        Node first = head.next;
        while(first.next != null){
            first = first.next;
        }
        return first;
    }

    public void append(int newValue){
        if (head.next == null){
            head.next = new Node(newValue);
        } else {
            getLast().next = new Node(newValue);
        }
    }

    public Node findFirst(int value){
        Node first = head.next;
        while(first.value != value && first.next != null){
            first = first.next;
        }
        if (first.value == value){
            return first;
        } else {
            return null;
        }
    }

    public boolean insertAfter(int preValue, int newValue){
        if (findFirst(preValue) != null){
            Node first = findFirst(preValue);
            Node a = first.next;
            first.next = new Node(newValue);
            first.next.next = a;
            return true;
        }
        return false;
    }

    public boolean delete(int value){
        Node first = head.next;
        if (findFirst(value) != null){
            Node temp = new Node(0);
            while(first.value != value && first.next != null){
                temp = first;
                first = first.next;
            }
            temp.next = findFirst(value).next;
            return true;
        }
        return false;
    }

}

