package stackqueue;

import java.util.Stack;

public class StackQueue {
    private Stack<Integer> stackIn;
    private Stack<Integer> stackOut;

    public StackQueue() {
        stackIn = new Stack<>();
        stackOut = new Stack<>();
    }

    // Enqueue element
    public void enqueue(int item) {
        stackIn.push(item);
        System.out.println(item + " enqueued to queue");
    }

    // Dequeue element
    public int dequeue() {
        if (isEmpty()) {
            System.out.println("Queue is empty!");
            return -1;
        }
        if (stackOut.isEmpty()) {
            while (!stackIn.isEmpty()) {
                stackOut.push(stackIn.pop());
            }
        }
        int removed = stackOut.pop();
        System.out.println(removed + " dequeued from queue");
        return removed;
    }

    // Peek at front element
    public int peek() {
        if (isEmpty()) {
            System.out.println("Queue is empty!");
            return -1;
        }
        if (stackOut.isEmpty()) {
            while (!stackIn.isEmpty()) {
                stackOut.push(stackIn.pop());
            }
        }
        return stackOut.peek();
    }

    // Check if queue is empty
    public boolean isEmpty() {
        return stackIn.isEmpty() && stackOut.isEmpty();
    }

    // Display queue (for demo)
    public void display() {
        Stack<Integer> tempOut = new Stack<>();
        tempOut.addAll(stackOut);

        Stack<Integer> tempIn = new Stack<>();
        tempIn.addAll(stackIn);

        // Reverse tempOut to print correctly
        Stack<Integer> reverseOut = new Stack<>();
        while (!tempOut.isEmpty()) {
            reverseOut.push(tempOut.pop());
        }

        System.out.print("Queue: ");
        for (int item : reverseOut) {
            System.out.print(item + " ");
        }

        // Elements in stackIn should be printed in insertion order
        for (int i = 0; i < tempIn.size(); i++) {
            System.out.print(tempIn.get(i) + " ");
        }
        System.out.println();
    }

    public static void main(String[] args) {
        StackQueue queue = new StackQueue();

        queue.enqueue(10);
        queue.enqueue(20);
        queue.enqueue(30);

        queue.display();

        System.out.println("Front element is: " + queue.peek());

        queue.dequeue();
        queue.display();
    }
}
