package edu.uoc.ds.adt;

import edu.uoc.ds.adt.sequential.Queue;
import edu.uoc.ds.traversal.Iterator;
import org.junit.After;
import org.junit.Assert;
import org.junit.Before;
import org.junit.Test;

import static org.junit.Assert.*;
import static org.junit.Assert.assertTrue;
import static edu.uoc.ds.adt.util.TestUtils.isPrime;

public class PR1QueueTest {
    PR1Queue pr1q;

    private void fillQueue() {
        //for (char c = '0'; c < '9'; c++) {pr1q.add(Character.valueOf(c));}
        int count = 0;
        int num = 2;
        while (count < 15){
            if (isPrime(num)) {
                pr1q.add(num);
                count++;
            }
            num++;
        }
    }


    @Before
    public void setUp() {
        this.pr1q = new PR1Queue();

        assertNotNull(this.pr1q.getQueue());
        fillQueue();
    }

    @After
    public void release() {
        this.pr1q = null;
    }


    @org.junit.Test
    public void queueTest() {
        assertEquals(this.pr1q.CAPACITY, this.pr1q.getQueue().size());
        Assert.assertEquals(Integer.valueOf(2), pr1q.poll());
        Assert.assertEquals(Integer.valueOf(3), pr1q.poll());
        Assert.assertEquals(Integer.valueOf(5), pr1q.poll());
        Assert.assertEquals(Integer.valueOf(7), pr1q.poll());
        Assert.assertEquals(Integer.valueOf(11), pr1q.poll());
        Assert.assertEquals(Integer.valueOf(13), pr1q.poll());
        Assert.assertEquals(Integer.valueOf(17), pr1q.poll());
        Assert.assertEquals(Integer.valueOf(19), pr1q.poll());
        Assert.assertEquals(Integer.valueOf(23), pr1q.poll());
        Assert.assertEquals(Integer.valueOf(29), pr1q.poll());
        Assert.assertEquals(Integer.valueOf(31), pr1q.poll());
        Assert.assertEquals(Integer.valueOf(37), pr1q.poll());
        Assert.assertEquals(Integer.valueOf(41), pr1q.poll());
        Assert.assertEquals(Integer.valueOf(43), pr1q.poll());
        Assert.assertEquals(Integer.valueOf(47), pr1q.poll());
        assertEquals(0, this.pr1q.getQueue().size());
    }

    @Test
    public void queueTest2() {

        Queue<Integer> queue = pr1q.getQueue();
        Iterator<Integer> it = queue.values();

        Assert.assertTrue(it.hasNext());
        Assert.assertEquals(Integer.valueOf(2), it.next());

        Assert.assertTrue(it.hasNext());
        Assert.assertEquals(Integer.valueOf(3), it.next());

        Assert.assertTrue(it.hasNext());
        Assert.assertEquals(Integer.valueOf(5), it.next());

        Assert.assertTrue(it.hasNext());
        Assert.assertEquals(Integer.valueOf(7), it.next());

        Assert.assertTrue(it.hasNext());
        Assert.assertEquals(Integer.valueOf(11), it.next());

        Assert.assertTrue(it.hasNext());
        Assert.assertEquals(Integer.valueOf(13), it.next());

        Assert.assertTrue(it.hasNext());
        Assert.assertEquals(Integer.valueOf(17), it.next());

        Assert.assertTrue(it.hasNext());
        Assert.assertEquals(Integer.valueOf(19), it.next());

        Assert.assertTrue(it.hasNext());
        Assert.assertEquals(Integer.valueOf(23), it.next());

        Assert.assertTrue(it.hasNext());
        Assert.assertEquals(Integer.valueOf(29), it.next());

        Assert.assertTrue(it.hasNext());
        Assert.assertEquals(Integer.valueOf(31), it.next());

        Assert.assertTrue(it.hasNext());
        Assert.assertEquals(Integer.valueOf(37), it.next());

        Assert.assertTrue(it.hasNext());
        Assert.assertEquals(Integer.valueOf(41), it.next());

        Assert.assertTrue(it.hasNext());
        Assert.assertEquals(Integer.valueOf(43), it.next());

        Assert.assertTrue(it.hasNext());
        Assert.assertEquals(Integer.valueOf(47), it.next());

        Assert.assertFalse(it.hasNext());

    }

}
