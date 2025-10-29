import java.util.*;

public class Lqueue {
    public final int max = 6;
    public int arry[] = new int[max];
    public int F = -1;
    public int R = -1;

    public void enqueue(int data) {
        if (R == max - 1) {
            System.out.println("OVERFLOW: Queue is full.");
            return;
        }
        if (F == -1) { 
            F = 0;
        }
        R++;
        arry[R] = data;
        System.out.println("Enqueued " + data);
    }

    public void dequeue() {
        if (F == -1 || F > R) { // Check for an empty queue
            System.out.println("UNDERFLOW: Queue is empty.");
            return;
        }
        int dedata = arry[F];
        F++;
        System.out.println("Dequeued: " + dedata);

        
        if (F > R) {
            F = -1;
            R = -1;
        }
    }

    public void print() {
        if (F == -1) {
            System.out.println("Queue is empty.");
            return;
        }
        System.out.print("The queue is: ");
        for (int i = F; i <= R; i++) {
            System.out.print(arry[i] + " ");
        }
        System.out.println();
    }

    public static void main(String[] args) {
        Lqueue q = new Lqueue();
        q.enqueue(12);
        q.enqueue(15);
        q.print(); // Output: The queue is: 12 15
        q.dequeue(); // Output: Dequeued: 12
        q.print(); // Output: The queue is: 15
        q.enqueue(20);
        q.enqueue(25);
        q.enqueue(30);
        q.print(); // Output: The queue is: 15 20 25 30
        q.enqueue(35); // Output: OVERFLOW: Queue is full.
        q.dequeue(); // Output: Dequeued: 15
        q.print(); // Output: The queue is: 20 25 30
    }
}