public class Main {
    public static void main(String[] args) {
        QueueADT queue = new LinkedQueue();

        queue.enqueue(10);
        queue.enqueue(20);
        queue.enqueue(30);

        System.out.println("Size: " + queue.size());
        System.out.println("Removed: " + queue.dequeue());
        System.out.println("Removed: " + queue.dequeue());
        System.out.println("Is empty? " + queue.isEmpty());
        System.out.println("Removed: " + queue.dequeue());
        System.out.println("Is empty? " + queue.isEmpty());
    }
}

