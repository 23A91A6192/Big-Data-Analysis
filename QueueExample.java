import java.util.*;
class QueueExample {
    public static void main(String[] args) {
        Queue<Integer> queue = new LinkedList<>();
        queue.add(10);   // Enqueue
        queue.add(20);
        queue.add(30);
        System.out.println("Elements is the Queue"+queue);
        int removed = queue.remove(); 
        System.out.println("After removing elements"+queue); // Dequeue
        System.out.println("Removed element" +removed);
        int front = queue.peek();  
        System.out.println("Top element"+front);    // Peek
        boolean empty = queue.isEmpty();
        System.out.println("Checks if Queue is empty" +empty); // Check if empty
        int size = queue.size();
        System.out.println("No.of elements in the queue" +size);
    }}

