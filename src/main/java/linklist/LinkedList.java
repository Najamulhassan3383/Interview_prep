package linklist;

import java.util.logging.Logger;

public class LinkedList<T> {

    private static final Logger logger = Logger.getLogger(LinkedList.class.getName());
    private Node<T> head;
    private Node<T> tail;
    private int size;

    LinkedList(T value){
        Node<T> newNode = new Node<>(value);
        this.head = newNode;
        this.tail = newNode;
        this.size = 1;
    }


    public void append(T value){
        Node<T> newNode = new Node<>(value);
        tail.next = newNode;
        tail = newNode;
        size++;
    }

    public void removeLast(){
        if(this.size == 0){
            return;
        }
        Node<T> temp = this.head;
        while(temp.next != this.tail){
            temp = temp.next;
        }
        this.tail = temp;
    }

    public void prepend(T value) {
        Node<T> newNode = new Node<>(value);
        newNode.next = this.head;
        this.head = newNode;
    }

    public void removeFirst(){
        if(this.size == 0){
            return;
        }
        this.head = this.head.next;
    }

    public T getValue(int index){
        if(index < 0 || index >= size){
            return null;
        }
        Node<T> temp = this.head;
        for(int i = 0; i < index; i++){
            temp = temp.next;
        }
        return temp.value;
    }

    public void setValue(int index, T value){
        if(index < 0 || index >= size){
            return;
        }
        Node<T> temp = this.head;
        for(int i = 0; i < index; i++){
            temp = temp.next;
        }
        temp.value = value;
    }

    public void reverse(){
        if(this.size == 0){
            return;
        }
        if(this.size == 1){
            this.head = this.tail;
            return;
        }
        Node<T> temp  = this.head;
        this.head = this.tail;
        this.tail = temp;

        Node<T> before = null;
        Node<T> after = temp;

        while(after.next != null){
            after = after.next;
            temp.next = before;
            before = temp;
            temp = after;
        }
    }

    public void printList() {
        Node temp = head;
        while (temp != null) {
            logger.info((String) temp.value);
            temp = temp.next;
        }
    }

    public void printAll() {
        if (this.size == 0) {
            logger.warning("Head: null");
            logger.warning("Tail: null");
        } else {
            logger.info("Head: " + head.value);
            logger.info("Tail: " + tail.value);
        }
        logger.info("Size:" + this.size );
        logger.info("\nLinked List:");
        if (this.size  == 0) {
            logger.info("empty");
        } else {
            printList();
        }
    }
}
