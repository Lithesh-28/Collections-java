package queueDemo;

import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.BlockingQueue;

class Producer implements Runnable{
    BlockingQueue<Integer> queue;
    private int value = 0;

    public Producer(BlockingQueue<Integer> queue){
        this.queue = queue;
    }

    @Override
    public void run() {
        try{
            while (true) {
                System.out.println("Producer produced: "+value);
                queue.put(value++);
                Thread.sleep(1000);
            }
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            System.out.println("Producer got Interrupted");
        }
    }
}
class Consumer implements Runnable{
    BlockingQueue<Integer> queue;

    public Consumer(BlockingQueue<Integer> queue){
        this.queue = queue;
    }

    @Override
    public void run() {
        while (true) {
            try{
            Integer value = queue.take();
            System.out.println("Consumer Consumed: "+value);
            Thread.sleep(2000);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                System.out.println("Consumer got Interrupted");
            }
        }
    }
}

public class BlockingQueueDemo {
    public static void main(String[] args) {

        //Thread-safe
        //wait for queue to become non-empty/wait for safe
        //simplify concurrency problem like producer consumer
        BlockingQueue<Integer> bQueue = new ArrayBlockingQueue<>(5);

        Thread t1 = new Thread(new Producer(bQueue));
        Thread t2 = new Thread(new Consumer(bQueue));

        t1.start();
        t2.start();
    }
}
