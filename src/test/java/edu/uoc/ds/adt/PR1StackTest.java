package edu.uoc.ds.adt;

import edu.uoc.ds.adt.sequential.Queue;
import edu.uoc.ds.traversal.Iterator;
import org.junit.After;
import org.junit.Assert;
import org.junit.Before;
import org.junit.Test;

import java.util.ArrayDeque;

import static org.junit.Assert.*;
import static edu.uoc.ds.adt.util.TestUtils.isPrime;

public class PR1StackTest {

    PR1Stack pr1q;

    private void fillStack() {
        //for (char c = '0'; c < '9'; c++) {
        //    pr1q.push(c);
        //}
        int count = 0;
        int num = 2;
        while (count < 15){
            if (isPrime(num)) {
                pr1q.push(num);
                count++;
            }
            num++;
        }


    }

    @Before
    public void setUp() {
        this.pr1q = new PR1Stack();

        assertNotNull(this.pr1q.getStack());
        this.fillStack();

    }

    @After
    public void release() {
        this.pr1q = null;
    }


    @org.junit.Test
    public void stackTest() {
        Assert.assertEquals(this.pr1q.CAPACITY, this.pr1q.getStack().size());

        Assert.assertEquals(Integer.valueOf(47), pr1q.pop());
        Assert.assertEquals(Integer.valueOf(43), pr1q.pop());
        Assert.assertEquals(Integer.valueOf(41), pr1q.pop());
        Assert.assertEquals(Integer.valueOf(37), pr1q.pop());
        Assert.assertEquals(Integer.valueOf(31), pr1q.pop());
        Assert.assertEquals(Integer.valueOf(29), pr1q.pop());
        Assert.assertEquals(Integer.valueOf(23), pr1q.pop());
        Assert.assertEquals(Integer.valueOf(19), pr1q.pop());
        Assert.assertEquals(Integer.valueOf(17), pr1q.pop());
        Assert.assertEquals(Integer.valueOf(13), pr1q.pop());
        Assert.assertEquals(Integer.valueOf(11), pr1q.pop());
        Assert.assertEquals(Integer.valueOf(7),  pr1q.pop());
        Assert.assertEquals(Integer.valueOf(5),  pr1q.pop());
        Assert.assertEquals(Integer.valueOf(3),  pr1q.pop());
        Assert.assertEquals(Integer.valueOf(2),  pr1q.pop());

        Assert.assertEquals(0, this.pr1q.getStack().size());
    }

}
