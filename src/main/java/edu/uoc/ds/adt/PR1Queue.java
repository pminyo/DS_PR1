package edu.uoc.ds.adt;


import edu.uoc.ds.adt.sequential.Queue;
import edu.uoc.ds.adt.sequential.QueueArrayImpl;

public class PR1Queue {

    public final int CAPACITY = 15;

    //private Queue<Character> queue;
    private Queue<Integer> queue;

    public PR1Queue() {
        newQueue();
    }
    public void newQueue() {
        queue = new QueueArrayImpl<>(CAPACITY);
    }

    //public Queue<Character> getQueue() {return this.queue;}

    public Queue<Integer> getQueue() {
        return this.queue;
    }

    //public void add(Character num) {this.queue.add(num);}
    public void add(Integer num) {
        this.queue.add(num);
    }

    //public Character poll() {return this.queue.poll();}
    public Integer poll() {
        return this.queue.poll();
    }
}
